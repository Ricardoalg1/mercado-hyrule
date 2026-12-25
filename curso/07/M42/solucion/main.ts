const args = process.argv.slice(2);
const cliente={post:(id:number,precio:number)=>id===1 ? "duplicado" : 2*precio};
console.log(cliente.post(Number(args[0]),Number(args[1])));