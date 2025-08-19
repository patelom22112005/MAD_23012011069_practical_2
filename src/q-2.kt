import java.io.File
import java.io.FileNotFoundException
import java.io.IOException

fun safeFileRead(path: String?): String {
    val filePath = path ?: return "No file path provided."

    return try {
        File(filePath).readText()
    } catch (e: FileNotFoundException) {
        "File not found: $filePath"
    } catch (e: IOException) {
        "Error reading file: ${e.message}"
    }
}

fun main() {
    println(safeFileRead(null))  // No file path provided.
    println(safeFileRead("nonexistent.txt")) // File not found
}
