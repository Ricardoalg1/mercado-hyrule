const args = process.argv.slice(2);
const proveedor = () => ({get:(url:string) => "GET "+url});
const cliente = proveedor();
console.log(cliente.get("/productos/"+args[0]));