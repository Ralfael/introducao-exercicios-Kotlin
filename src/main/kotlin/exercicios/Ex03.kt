// Exercicio 3:

fun somaEx3(i: Int, j: Int) = i + j
fun catEx3(i: String, j: String): String = "${i}${j}"

fun foo(a: Int, b: Int, operacao: (Int, Int) -> Int): Int = operacao(a, b)
fun bar(a: String, b: String, operacao: (String, String) -> String): String = operacao(a, b)

fun main() {
    println(foo(10, 20, ::somaEx3))
    println(bar("Ped", "ro", ::catEx3))
}
