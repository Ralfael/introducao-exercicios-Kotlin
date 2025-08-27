package exercicios

// Exercicio 2:
fun main() {
    val familiaMap: MutableMap<String, String> = mutableMapOf(
        Pair("Pai", "Pedro"),
        Pair("Mãe", "Marcela"),
        Pair("Filho", "João"),
        Pair("Caçula", "Cadu"),
        Pair("Pet", "Paçoca")
    )

    familiaMap.forEach { (parente, nome) ->
        println("$parente: $nome")
    }
}