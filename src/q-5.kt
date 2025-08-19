fun main() {
    println("Enter a paragraph:")
    val paragraph = readLine()?.trim().orEmpty()

    val topWords = paragraph
        .lowercase() // Ignore case
        .split("\\W+".toRegex()) // Split on non-word characters
        .filter { it.isNotBlank() } // Remove empty strings
        .groupingBy { it } // Group by word
        .eachCount() // Count occurrences
        .toList() // Convert to list of pairs
        .sortedByDescending { it.second } // Sort by frequency
        .take(5) // Take top 5

    println("Top 5 words:")
    for ((word, count) in topWords) {
        println("$word → $count")
    }
}
