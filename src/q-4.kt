fun main() {
    println("Enter integers separated by spaces:")
    val numbers = readLine()
        ?.trim()
        ?.split(" ")
        ?.mapNotNull { it.toIntOrNull() }
        ?: emptyList()

    var smallCount = 0
    var mediumCount = 0
    var largeCount = 0

    for (num in numbers) {
        when (num) {
            in 1..10 -> smallCount++
            in 11..100 -> mediumCount++
            in 101..Int.MAX_VALUE -> largeCount++
            else -> {} // Ignore 0 or negatives
        }
    }

    println("Small (1–10): $smallCount")
    println("Medium (11–100): $mediumCount")
    println("Large (101+): $largeCount")
}
