fun greet(name: String = "Guest", punctuation: Char = '!') {
    println("Hello, $name$punctuation")
}

fun main(args: Array<String>) {
    var name: String? = null
    var punctuation: Char? = null
    var i = 0
    while (i < args.size) {
        when (args[i]) {
            "--name" -> {
                if (i + 1 < args.size) name = args[i + 1]
                i += 2
            }
            "--punctuation" -> {
                if (i + 1 < args.size) punctuation = args[i + 1].first()
                i += 2
            }
            else -> i++
        }
    }
    if (name != null && punctuation != null) {
        greet(name, punctuation)
    } else if (name != null) {
        greet(name = name)
    } else if (punctuation != null) {
        greet(punctuation = punctuation)
    } else {
        greet()
    }
}
