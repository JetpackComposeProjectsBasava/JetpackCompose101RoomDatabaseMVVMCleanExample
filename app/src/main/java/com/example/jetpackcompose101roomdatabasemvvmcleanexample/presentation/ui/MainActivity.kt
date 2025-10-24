package com.example.jetpackcompose101roomdatabasemvvmcleanexample.presentation.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.jetpackcompose101roomdatabasemvvmcleanexample.domain.model.UserModel
import com.example.jetpackcompose101roomdatabasemvvmcleanexample.presentation.viewModel.UserViewModel
import com.example.jetpackcompose101roomdatabasemvvmcleanexample.ui.theme.JetpackCompose101RoomDatabaseMVVMCleanExampleTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetpackCompose101RoomDatabaseMVVMCleanExampleTheme {
                val viewModel: UserViewModel = hiltViewModel()
                MainScreen(viewModel)
                /**
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                Greeting(
                name = "Android",
                modifier = Modifier.padding(innerPadding)
                )
                }
                 */
            }
        }
    }
}

@Composable
fun MainScreen(viewModel: UserViewModel, modifier: Modifier = Modifier) {
    val userModels by viewModel.users.collectAsState()
    val firstName = remember { mutableStateOf("") }
    val lastName = remember { mutableStateOf("") }
    val age = remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp)
    ) {
        Spacer(modifier = Modifier.padding(20.dp))
        Text(
            text = "MVVM Clean Architecture",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Text(
            text = "Room Database Example",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        OutlinedTextField(value = firstName.value,
            onValueChange = { firstName.value = it },
            label = { Text("First Name") })
        Spacer(modifier = Modifier.height(10.dp))
        OutlinedTextField(value = lastName.value,
            onValueChange = { lastName.value = it },
            label = { Text("Last Name") })
        Spacer(modifier = Modifier.height(10.dp))
        OutlinedTextField(value = age.value,
            onValueChange = { age.value = it },
            label = { Text("Age") })
        Spacer(modifier = Modifier.height(10.dp))
        Text(text = "Note:", fontWeight = FontWeight.Bold)
        Text(text = "• To update a User, the first name and last name must match an existing user.")
        Text(text = "• Only the age can be updated.")
        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = {
                    if (firstName.value.isNotBlank() && lastName.value.isNotBlank() && age.value.isNotBlank()) {
                        viewModel.addOrUpdateUser(
                            firstName.value,
                            lastName.value,
                            age.value.toInt()
                        )
                    }
                }, modifier = Modifier.weight(1f)
            ) {
                Text("Add / Update User")
            }
            Button(
                onClick = {
                    viewModel.deleteAll()
                }, modifier = Modifier.weight(1f)
            ) {
                Text("Delete All Users")
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        HorizontalDivider(
            modifier = Modifier.padding(vertical = 10.dp), thickness = 10.dp, color = Color.Black
        )
        LazyColumn {
            items(userModels) { userModel ->
                UserItem(userModel = userModel, onDelete = { viewModel.deleteUser(userModel) })
            }
        }
    }
}

@Composable
fun UserItem(userModel: UserModel, onDelete: (UserModel) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp, horizontal = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp), // Softer elevation
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            Text(
                text = "${userModel.firstName} ${userModel.lastName}",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = "Age: ${userModel.age}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Normal
            )
            TextButton(onClick = { onDelete(userModel) }) {
                Text("Delete")
            }
        }
    }
}

/******************************************************************/
/******************************************************************/
/******************************************************************/

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    JetpackCompose101RoomDatabaseMVVMCleanExampleTheme {
        Greeting("Android")
    }
}