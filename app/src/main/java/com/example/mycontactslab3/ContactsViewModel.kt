package com.example.mycontactslab3

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ContactsViewModel : ViewModel() {
    // Список контактів, який автоматично оновлює екран при змінах
    private val _contacts = MutableStateFlow<List<Contact>>(emptyList())
    val contacts: StateFlow<List<Contact>> = _contacts.asStateFlow()

    fun addContact(name: String, phone: String, email: String) {
        val newContact = Contact(name = name, phone = phone, email = email)
        _contacts.value = _contacts.value + newContact
    }

    fun updateContact(id: String, name: String, phone: String, email: String) {
        _contacts.value = _contacts.value.map {
            if (it.id == id) it.copy(name = name, phone = phone, email = email) else it
        }
    }

    fun deleteContact(id: String) {
        _contacts.value = _contacts.value.filter { it.id != id }
    }

    fun getContactById(id: String): Contact? {
        return _contacts.value.find { it.id == id }
    }
}