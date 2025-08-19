fun main() {
    println("Simple Kotlin REPL Calculator")
    println("Type an expression (or 'exit' to quit)")

    while (true) {
        print("> ")
        val input = readLine()?.trim() ?: continue
        if (input.lowercase() == "exit") break

        try {
            val result = evaluateExpression(input)
            println("= $result")
        } catch (e: Exception) {
            println("Error: ${e.message}")
        }
    }
}

fun evaluateExpression(expr: String): Double {
    val tokens = expr.split(" ").filter { it.isNotBlank() }.toMutableList()
    var i = 0
    while (i < tokens.size) {
        when (tokens[i]) {
            "*" -> {
                val left = tokens[i - 1].toDouble()
                val right = tokens[i + 1].toDouble()
                tokens[i - 1] = (left * right).toString()
                tokens.removeAt(i) // remove "*"
                tokens.removeAt(i) // remove right operand
                i--
            }
            "/" -> {
                val left = tokens[i - 1].toDouble()
                val right = tokens[i + 1].toDouble()
                tokens[i - 1] = (left / right).toString()
                tokens.removeAt(i)
                tokens.removeAt(i)
                i--
            }
        }
        i++
    }
    i = 0
    while (i < tokens.size) {
        when (tokens[i]) {
            "+" -> {
                val left = tokens[i - 1].toDouble()
                val right = tokens[i + 1].toDouble()
                tokens[i - 1] = (left + right).toString()
                tokens.removeAt(i)
                tokens.removeAt(i)
                i--
            }
            "-" -> {
                val left = tokens[i - 1].toDouble()
                val right = tokens[i + 1].toDouble()
                tokens[i - 1] = (left - right).toString()
                tokens.removeAt(i)
                tokens.removeAt(i)
                i--
            }
        }
        i++
    }

    return tokens.first().toDouble()
}
