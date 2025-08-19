class BankAccount(private var balance: Double) {
    internal val auditLog = mutableListOf<String>()

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            auditLog.add("Deposited: $amount")
            println("Deposited $$amount. New balance: $$balance")
        } else {
            println("Deposit amount must be positive.")
        }
    }

    fun withdraw(amount: Double) {
        if (amount > 0 && amount <= balance) {
            balance -= amount
            auditLog.add("Withdrew: $amount")
            println("Withdrew $$amount. New balance: $$balance")
        } else {
            println("Invalid withdraw amount or insufficient funds.")
        }
    }

    fun getBalance(): Double {
        return balance
    }
}

fun main() {
    val account = BankAccount(1000.0)

    account.deposit(500.0)      // ✅ Works
    account.withdraw(200.0)     // ✅ Works

    println("Current balance: $${account.getBalance()}") // ✅ Works
    println("Audit log (accessible in module): ${account.auditLog}")
}
