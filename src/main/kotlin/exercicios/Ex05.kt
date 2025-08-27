package exercicios

// Exercicio 5:
// Funções de alta ordem
fun processaInteiro(i: Int, f: (Int) -> Int): Int {
    return f(i)
}

fun processaInteiros(i: Int, j: Int, f: (Int, Int) -> Int): Int {
    return f(i, j)
}

// Funções
fun soma(i: Int, j: Int): Int {
    return i + j
}

fun multiplica(i: Int, j: Int): Int {
    return i * j
}

fun raizQuadrada(numero: Int): Int {
    for (n in 1..numero) {
        if (n * n == numero) return n
    }
    return -1
}

// Main
fun main() {
    // Chamadas com funções
    println(processaInteiros(3, 5, ::soma))        // soma
    println(processaInteiros(3, 5, ::multiplica))  // multiplica
    println(processaInteiro(25, ::raizQuadrada))   // raiz

    // Chamada lambda
    println(processaInteiros(3, 5) { i, j -> i + j }) // soma
    println(processaInteiros(3, 5) { i, j -> i * j }) // multiplica
    println(processaInteiro(25) { numero ->
        var resultado = -1
        for (n in 1..numero) {
            if (n * n == numero) {
                resultado = n
                break
            }
        }
        resultado
    })
}

// 1. Chamadas do primeiro passo
// 2. Chamadas do segundo passo