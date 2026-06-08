package com.example.mycontactslab3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
// Видали імпорт теми, якщо він підсвічується червоним, або додай свій:
// import com.example.mycontactslab3.ui.theme.MyContactsLab3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Твоя тема може називатися інакше (наприклад MyContactsLab3Theme)
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ContactsAppNavigation()
                }
            }
        }
    }
}

@Composable
fun ContactsAppNavigation() {
    val navController = rememberNavController()
    val viewModel: ContactsViewModel = viewModel()

    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            ContactsListScreen(navController = navController, viewModel = viewModel)
        }

        composable(
            route = "add?contactId={contactId}",
            arguments = listOf(navArgument("contactId") {
                type = NavType.StringType; nullable = true; defaultValue = null
            })
        ) { backStackEntry ->
            val contactId = backStackEntry.arguments?.getString("contactId")
            AddContactScreen(navController = navController, viewModel = viewModel, contactId = contactId)
        }

        composable(
            route = "details/{contactId}",
            arguments = listOf(navArgument("contactId") { type = NavType.StringType })
        ) { backStackEntry ->
            val contactId = backStackEntry.arguments?.getString("contactId")
            if (contactId != null) {
                DetailsContactScreen(navController = navController, viewModel = viewModel, contactId = contactId)
            }
        }
    }
}