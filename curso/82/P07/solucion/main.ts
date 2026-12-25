const a: string[] = process.argv.slice(2);
const stock: number = Number(a[0]);
const estado = stock === 0 ? "agotado" : "disponible";
console.log(`<span class="${estado}">${stock}</span>`);
