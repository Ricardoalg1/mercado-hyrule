const a: string[] = process.argv.slice(2);
const cambios: number[] = a.map(Number);
const total = cambios.reduce((s, n) => Math.max(0, s + n), 0);
console.log(total);
