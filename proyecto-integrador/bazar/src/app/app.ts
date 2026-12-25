import {Component, Injectable, inject, signal} from '@angular/core';
import {HttpClient, HttpInterceptorFn} from '@angular/common/http';
import {FormsModule} from '@angular/forms';

const api=location.port==='4200'?'http://127.0.0.1:8080':location.origin;
const caravana=api+'/productos/caravana';
interface Seguimiento {kafka:boolean;preparaciones:number;repeticiones:number;particion:number|null;posicion:number|null;recibo:boolean}
interface Recibo {id:string; nombre:string; total:number; ruta:string[]}
interface Pedido {id:string;producto:number;unidades:number;destino:string}
interface Producto { id:number; nombre:string; precio:number; stock:number }
const pase = signal('');
export const credencial:HttpInterceptorFn=(req,next)=>{
  if (!pase() || !(req.url===api+'/productos' || req.url.startsWith(api+'/productos/')))
    return next(req);
  return next(req.clone({setHeaders:{Authorization:'Bearer '+pase()}}));
};

@Injectable({providedIn:'root'})
export class Tienda {
  private http=inject(HttpClient);
  seguimiento(id:string){return this.http.get<Seguimiento>(caravana+'/seguimiento/'+id);}
  circuito(){return this.http.get<{estado:string;bloqueadas:number}>(caravana+'/circuito');}
  ruta(destino:string){return this.http.get<{origen:string,paradas:string[]}>(caravana+'/rutas/'+destino);}
  comprar(p:Pedido){return this.http.post<Recibo>(caravana+'/pedidos',p);}
  leer(id:string){return this.http.get<Recibo>(caravana+'/recibos/'+id);}
  entrar(clave:string) {return this.http.post<{token:string}>(api+'/pases',{nombre:'traveler',clave});}
  listar(){return this.http.get<Producto[]>(api+'/productos');}
  crear(p:Producto){return this.http.post<Producto>(api+'/productos',p);}
  cotizar(id:number){return this.http.get<{total:number}>(api+'/productos/'+id+'/cotizacion?unidades=2');}
}

@Component({selector:'app-root',imports:[FormsModule],templateUrl:'./app.html'})
export class App {
  private tienda=inject(Tienda);
  productos=signal<Producto[]>([]);
  mensaje=signal('');
  conectado=pase.asReadonly();
  clave='';
  nuevo:Producto={id:73,nombre:'Escudo de madera',precio:30,stock:2};
  destino='Tarrey';
  trayecto=signal('');
  pendiente=signal<Pedido|null>(null);
  ocupado=signal(false);
  ultimo=signal('');
  estado=signal<Seguimiento|null>(null);
  red=signal('');
  seguir(){
    const id=this.ultimo();
    this.tienda.seguimiento(id).subscribe({next:s=>{if(pase()&&id===this.ultimo())this.estado.set(s)},error:this.fallo});
  }
  revisar(){
    this.tienda.circuito().subscribe({next:r=>{if(pase())this.red.set('Rutas · '+r.estado+' · Bloqueadas '+r.bloqueadas)},error:this.fallo});
  }
  consultar(){
    const d=this.destino;
    this.tienda.ruta(d).subscribe({next:r=>{if(pase()&&this.destino===d)this.trayecto.set(r.paradas.join(' → ')+' · '+r.origen)},error:()=>this.trayecto.set('No se pudo consultar la ruta. Revisa la conexión y el pase.')});
  }
  enviar(p?:Producto){
    if(this.ocupado())return;
    const pedido=this.pendiente()??(p?{id:crypto.randomUUID(),producto:p.id,unidades:1,destino:this.destino}:null);
    if(!pedido)return;
    this.pendiente.set(pedido);this.ocupado.set(true);
    this.tienda.comprar(pedido).subscribe({next:r=>{
      this.ocupado.set(false);if(!pase())return;
      this.pendiente.set(null);this.estado.set(null);this.ultimo.set(r.id);this.seguir();this.listar();
      this.mensaje.set('Venta confirmada · '+r.nombre+' · '+r.total+' rupias. Consulta el recibo en unos segundos.');
    },error:e=>{
      this.ocupado.set(false);
      if(e.status===401){this.cerrar();return;}
      if(e.status===409||e.status===404){this.pendiente.set(null);this.listar();this.mensaje.set('Revisa las existencias y el destino.');return;}
      this.mensaje.set('No hay confirmación. Reintenta con el mismo identificador.');
    }});
  }
  recibo(){
    this.tienda.leer(this.ultimo()).subscribe({next:r=>{if(pase())this.mensaje.set(r?'MongoDB · '+r.nombre+' · '+r.total+' rupias · '+r.ruta.join(' → '):'Entrega pendiente. Vuelve a consultar en unos segundos.');},error:()=>this.mensaje.set('No se pudo consultar el recibo.')});
  }
  cerrar(){this.estado.set(null);this.red.set('');this.ultimo.set('');this.trayecto.set('');this.pendiente.set(null);pase.set('');this.productos.set([]);this.mensaje.set('');}
  fallo=(e:{status:number})=>{
    if(e.status===401)this.cerrar();
    this.mensaje.set(e.status===409?'Ese ID ya existe. Elige otro.':e.status===401?'Revisa el pase o vuelve a entrar.':'No se pudo completar. Revisa los datos y la conexión.');
  };
  entrar(){
    this.tienda.entrar(this.clave).subscribe({next:r=>{pase.set(r.token);this.listar();},error:this.fallo});
    this.clave='';
  }
  listar(){this.tienda.listar().subscribe({next:lista=>{if(pase())this.productos.set(lista)},error:this.fallo});}
  crear(){this.tienda.crear(this.nuevo).subscribe({next:p=>{this.mensaje.set(p.nombre+' registrado');this.listar();},error:this.fallo});}
  cotizar(p:Producto){this.tienda.cotizar(p.id).subscribe({next:r=>this.mensaje.set('Dos unidades de '+p.nombre+' · '+r.total+' rupias'),error:this.fallo});}
}
