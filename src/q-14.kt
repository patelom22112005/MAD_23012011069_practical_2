typealias UserId = String
data class User(val id: UserId, val name: String)
class UserService(private val users: List<User>) {
    fun getUser(id: UserId): User? {
        return users.find { it.id == id }
    }
}

fun main() {
    val users = listOf(
        User("u101", "Alice"),
        User("u102", "Bob"),
        User("u103", "Charlie")
    )

    val service = UserService(users)
    val userId: UserId = "u102"
    val user = service.getUser(userId)

    println(user ?: "User not found")
}
