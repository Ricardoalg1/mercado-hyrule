const args = process.argv.slice(2);
interface Producto { id: number }
const p: Producto = {id:Number(args[0])};
console.log(p.id+1);