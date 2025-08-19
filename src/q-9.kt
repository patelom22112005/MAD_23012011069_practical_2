fun String.toCamelCase(): String {
    val words = this.trim().split("\\s+".toRegex())
    if (words.isEmpty()) return this
    return words.first().lowercase() +
            words.drop(1).joinToString("") { it.replaceFirstChar { ch -> ch.uppercase() } }
}
fun String.isAnagram(other: String): Boolean {
    val cleanThis = this.lowercase().filter { it.isLetterOrDigit() }.toCharArray().sorted()
    val cleanOther = other.lowercase().filter { it.isLetterOrDigit() }.toCharArray().sorted()
    return cleanThis == cleanOther
}
fun String.truncate(maxLen: Int): String {
    require(maxLen >= 0) { "maxLen must be non-negative" }
    return if (this.length > maxLen) this.take(maxLen) + "..." else this
}

fun main() {
    println("hello world".toCamelCase())
    println("  kotlin   is fun  ".toCamelCase())
    println("Listen".isAnagram("Silent"))
    println("Hello".isAnagram("Olelh"))
    println("Kotlin".isAnagram("Java"))
    println("This is a long sentence".truncate(10))
    println("Short".truncate(10))
}
