const args = process.argv.slice(2);
const original = {url:args[0], auth:"sin-pase"};
const copia = original.url==="/productos" ? {...original,auth:"Bearer "+args[1]} : original;
console.log(copia.auth,original.auth);