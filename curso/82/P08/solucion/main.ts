const a: string[] = process.argv.slice(2);
const n: number = Number(a[0]);
console.log(Number.isInteger(n) && n >= 1 && n <= 10);
