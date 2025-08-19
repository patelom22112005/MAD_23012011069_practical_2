sealed class NetworkResult<out T> {
    data class Success<T>(val data: T) : NetworkResult<T>()
    data class Error(val code: Int, val msg: String) : NetworkResult<Nothing>()
}
fun fetchUserData(id: Int): NetworkResult<String> {
    return if (id == 1) {
        NetworkResult.Success("User: Alice")
    } else {
        NetworkResult.Error(404, "User not found")
    }
}
fun handleResult(result: NetworkResult<String>) {
    when (result) {
        is NetworkResult.Success -> println("✅ Data received: ${result.data}")
        is NetworkResult.Error -> println("❌ Error ${result.code}: ${result.msg}")
    }
}

fun main() {
    val result1 = fetchUserData(1)
    val result2 = fetchUserData(99)

    handleResult(result1)
    handleResult(result2)
}
