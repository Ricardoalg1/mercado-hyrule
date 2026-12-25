const args = process.argv.slice(2);
const proveedor = () => ({get:(url:string) => "GET "+url});
const cliente = /* TODO */;
console.log(cliente.get("/productos/"+args[0]));