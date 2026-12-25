const args = process.argv.slice(2);
let cantidad=0;
const flujo={subscribe:(o:any) => args[0]==="error" ? o.error() : o.next(args)};
/* TODO */
console.log(cantidad);