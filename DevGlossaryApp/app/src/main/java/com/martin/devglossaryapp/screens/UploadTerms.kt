package com.martin.devglossaryapp.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.martin.devglossaryapp.glossary.data.TermEntity
import com.martin.devglossaryapp.navigation.ROOT_UPLOADTERMS
import com.martin.devglossaryapp.navigation.ROOT_VIEWTERMS
import com.martin.devglossaryapp.viewmodel.TermViewModel
import com.martin.devglossaryapp.viewmodel.TermViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UploadTermScreen(
    navController: NavHostController,
    viewModel: TermViewModel // passed from AppNavHost
) {
    val context = LocalContext.current

    var keyword by remember { mutableStateOf(TextFieldValue("")) }
    var definition by remember { mutableStateOf(TextFieldValue("")) }
    var language by remember { mutableStateOf(TextFieldValue("")) }
    var tutorial by remember { mutableStateOf(TextFieldValue("")) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Upload Term") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = keyword,
                onValueChange = { keyword = it },
                label = { Text("Keyword") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = definition,
                onValueChange = { definition = it },
                label = { Text("Definition") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = language,
                onValueChange = { language = it },
                label = { Text("Language/Category") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = tutorial,
                onValueChange = { tutorial = it },
                label = { Text("Tutorial Link (optional)") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    if (keyword.text.isNotBlank() && definition.text.isNotBlank()) {
                        val newTerm = TermEntity(
                            id = 0,
                            keyword = keyword.text.trim(),
                            definition = definition.text.trim(),
                            language = language.text.trim(),
                            tutorial = tutorial.text.trim()
                        )

                        // Insert term and navigate AFTER success
                        viewModel.insertTerm(newTerm) {
                            Toast.makeText(
                                context,
                                "Term uploaded successfully!",
                                Toast.LENGTH_SHORT
                            ).show()

                            navController.navigate(ROOT_VIEWTERMS) {
                                launchSingleTop = true
                                restoreState = true
                                popUpTo(ROOT_UPLOADTERMS) { inclusive = true }
                            }
                        }
                    } else {
                        Toast.makeText(
                            context,
                            "Please fill in at least Keyword and Definition",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium
            ) { Text("Upload Term") }
        }
    }
}


