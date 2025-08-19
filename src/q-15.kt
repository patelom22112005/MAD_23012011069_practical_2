fun process(input: Any) {
    when (input) {
        is String -> {
            println("String of length ${input.length}")
            println("Uppercase: ${input.uppercase()}")
        }
        is Int -> {
            println("Int doubled: ${input * 2}")
        }
        is List<*> -> {
            println("List size: ${input.size}")
            println("Elements: ${input.joinToString()}")
        }
        else -> {
            println("Unknown type, toString(): ${input.toString()}")
        }
    }
}

fun main() {
    process("Hello Kotlin")
    process(42)
    process(listOf("a", "b"))
    process(3.14)
}
