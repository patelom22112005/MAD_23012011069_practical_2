data class Contact(val name: String, val phone: String)
fun addContact(contacts: List<Contact>, contact: Contact): List<Contact> {
    return contacts + contact
}

fun removeContact(contacts: List<Contact>, contact: Contact): List<Contact> {
    return contacts - contact
}
fun updateContact(
    contacts: List<Contact>,
    oldName: String,
    newContact: Contact
): List<Contact> {
    return contacts.map {
        if (it.name == oldName) newContact else it
    }
}

fun main() {
    var contacts = listOf<Contact>()
    contacts = addContact(contacts, Contact("Alice", "123-456"))
    contacts = addContact(contacts, Contact("Bob", "987-654"))
    println("After adding: $contacts")
    contacts = updateContact(contacts, "Alice", Contact("Alice", "111-222"))
    println("After updating Alice: $contacts")
    contacts = removeContact(contacts, Contact("Bob", "987-654"))
    println("After removing Bob: $contacts")
}
