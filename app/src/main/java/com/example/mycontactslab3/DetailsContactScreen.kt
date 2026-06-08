package com.example.mycontactslab3

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsContactScreen(navController: NavController, viewModel: ContactsViewModel, contactId: String) {
    val contacts by viewModel.contacts.collectAsState()
    val contact = contacts.find { it.id == contactId }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Деталі контакту") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад")
                    }
                }
            )
        }
    ) { paddingValues ->
        if (contact != null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(text = "Ім'я: ${contact.name}", style = MaterialTheme.typography.titleLarge)
                Text(text = "Телефон: ${contact.phone}", style = MaterialTheme.typography.bodyLarge)
                if (contact.email.isNotBlank()) {
                    Text(text = "Email: ${contact.email}", style = MaterialTheme.typography.bodyLarge)
                }

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Button(onClick = { navController.navigate("add?contactId=${contact.id}") }) {
                        Text("Редагувати")
                    }
                    Button(
                        onClick = {
                            viewModel.deleteContact(contact.id)
                            navController.popBackStack()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                    ) {
                        Text("Видалити")
                    }
                }
            }
        }
    }
}