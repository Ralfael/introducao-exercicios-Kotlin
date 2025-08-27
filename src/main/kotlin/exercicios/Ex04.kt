//// Exercicio 4:

fun <T> xpto(a: T, b: T, operacao: (T, T) -> T): T {
    return operacao(a, b)
}

fun somaEx4(a: Int, b: Int) = a + b
fun catEx4(a: String, b: String) = "$a$b"

fun main() {
    println(xpto(2, 3, ::somaEx4))
    println(xpto("Jo", "ão", ::catEx4))
}
