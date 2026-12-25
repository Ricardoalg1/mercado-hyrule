const fs=require("fs"),vm=require("vm"),window={};
for(let f of ['academy163-data','campaign164','expansion166','caravana167','relevo168','academy159']){
 let code=fs.readFileSync(f+'.js','utf8');
 if(f==='academy159')code=code.split('  let track=')[0]+'return paths;})();';
 vm.runInNewContext(code,{window})
}
let free=0,rows=[];
window.Academy159.forEach((c,r)=>c.lessons.forEach((l,i)=>{
 let [titulo,tema,teoria,codigo,pregunta,opciones,respuesta,porque]=l,m=l.lab;
 let id=m?(m.choices?m.code:'M'+String(m.num).padStart(2,'0')):'F'+String(++free).padStart(2,'0');
 rows.push({id,route:r,index:i,capitulo:r<10?r+40:r-9,capituloTitulo:c.name,region:c.zone,titulo,tema,teoria,codigo,pregunta,opciones,respuesta,porque,reto:m?.task||l.task||pregunta})
}));
console.log(JSON.stringify(rows,null,1))
