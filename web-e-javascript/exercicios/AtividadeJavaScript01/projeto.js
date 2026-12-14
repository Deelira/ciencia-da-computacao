const array = ["josé", "joão", "maria", "joaquim", "silva"]

array.forEach(valor => {
    console.log(valor)
});

const arrayNumeros = [1,2,3,4,5]

const numerosQuadrados = arrayNumeros.map(function(num){
    return num * 2;
})

console.log(arrayNumeros)

console.log(numerosQuadrados)

const numerosImpares = arrayNumeros.filter(
    numero => numero % 2 !== 0
);

console.log(numerosImpares)
