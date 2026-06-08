package com.example.mycontactslab3

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddContactScreen(
    navController: NavController,
    viewModel: ContactsViewModel,
    contactId: String? = null
) {
    val existingContact = contactId?.let { viewModel.getContactById(it) }

    var name by remember { mutableStateOf(existingContact?.name ?: "") }
    var phone by remember { mutableStateOf(existingContact?.phone ?: "") }
    var email by remember { mutableStateOf(existingContact?.email ?: "") }

    Scaffold(
        topBar = {
            TopAppBar(title = {
                Text(if (existingContact == null) "Додати контакт" else "Редагувати контакт")
            })
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = name, onValueChange = { name = it },
                label = { Text("Ім'я") }, modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = phone, onValueChange = { phone = it },
                label = { Text("Номер телефону") }, modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = email, onValueChange = { email = it },
                label = { Text("Email (опціонально)") }, modifier = Modifier.fillMaxWidth()
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(onClick = { navController.popBackStack() }) {
                    Text("Скасувати")
                }
                Button(onClick = {
                    if (name.isNotBlank() && phone.isNotBlank()) {
                        if (existingContact == null) {
                            viewModel.addContact(name, phone, email)
                        } else {
                            viewModel.updateContact(contactId, name, phone, email)
                        }
                        // Повертаємось на екран списку
                        navController.navigate("list") {
                            popUpTo("list") { inclusive = true }
                        }
                    }
                }) {
                    Text("Зберегти")
                }
            }
        }
    }
}