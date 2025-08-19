class Repository<T>(private val items: MutableList<T> = mutableListOf()) {

    fun add(item: T) {
        items.add(item)
    }

    fun remove(item: T) {
        items.remove(item)
    }

    fun find(predicate: (T) -> Boolean): List<T> {
        return items.filter(predicate)
    }

    fun getAll(): List<T> {
        return items.toList() // Return copy to avoid external modification
    }
}
data class User(val id: Int, val name: String)

fun main() {
    // Repository for Users
    val userRepo = Repository<User>()
    userRepo.add(User(1, "Alice"))
    userRepo.add(User(2, "Bob"))
    userRepo.add(User(3, "Charlie"))

    println("All users: ${userRepo.getAll()}")
    println("Find users with name starting with 'A': ${userRepo.find { it.name.startsWith("A") }}")

    userRepo.remove(User(1, "Alice")) // Works because data class implements equals()
    println("After removal: ${userRepo.getAll()}")

    println("-----")
    val intRepo = Repository<Int>()
    intRepo.add(10)
    intRepo.add(20)
    intRepo.add(30)

    println("All numbers: ${intRepo.getAll()}")
    println("Find numbers > 15: ${intRepo.find { it > 15 }}")
}
