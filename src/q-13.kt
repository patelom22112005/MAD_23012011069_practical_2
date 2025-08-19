import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
object Logger {
    private val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")

    fun log(level: String, msg: String) {
        val timestamp = LocalDateTime.now().format(formatter)
        println("[$timestamp] [$level] $msg")
    }
}
fun doSomething() {
    Logger.log("INFO", "Doing something important...")
}

fun calculateSum(a: Int, b: Int) {
    val sum = a + b
    Logger.log("DEBUG", "Calculated sum of $a and $b = $sum")
}

fun main() {
    Logger.log("INFO", "Application started")

    doSomething()
    calculateSum(5, 7)

    Logger.log("WARN", "Application ending soon")
}
