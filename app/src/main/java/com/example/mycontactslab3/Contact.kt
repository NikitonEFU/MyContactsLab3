package com.example.mycontactslab3 // Заміни на свою назву, якщо вона відрізняється

import java.util.UUID

data class Contact(
    val id: String = UUID.randomUUID().toString(), // Автоматично генерує унікальний ID
    val name: String,
    val phone: String,
    val email: String
)