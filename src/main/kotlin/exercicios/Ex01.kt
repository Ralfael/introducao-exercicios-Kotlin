package exercicios

// Exercicio 1:
val listaCursos: MutableList<String> = mutableListOf(
    "Sistemas para Dispositivos Móveis",
    "Análise e Desevolvimento de Sistemas"
)

fun main() {
    listaCursos.add("Técnico em Informática para Internet")
    listaCursos.add("Manutenção de Aeronaves")
    listaCursos.add("Técnico em Células")
    listaCursos.add("Processos Gerenciais")

    val cursosSistemas = listaCursos.filter { it.contains("Sistemas") } // imprime resultado esperado

    cursosSistemas.forEachIndexed { index, curso ->
        println("$index - $curso")
    }
}