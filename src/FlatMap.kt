fun main() {
    val list = listOf("abc", "de")
    val chars = list.flatMap { it.toList() }
    println(chars)
}