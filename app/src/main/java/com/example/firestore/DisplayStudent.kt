package com.example.firestore

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import java.nio.file.WatchEvent


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DisplayStudentScreen(viewModel: StudentViewModel = viewModel()) {

    var studentText by remember { mutableStateOf("") }
    var isEditing by remember { mutableStateOf(false) }
    var editID by remember { mutableStateOf("") }
    var editText by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Dashboard") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Blue,
                    titleContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier.padding(paddingValues)
                .padding(16.dp)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = studentText,
                    onValueChange = {studentText = it},
                    placeholder = { Text("Enter your name") },
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.colors(Color.White)
                )

                Spacer(Modifier.height(8.dp))

                Button(onClick = {
                    viewModel.addStudent(studentText)
                    studentText = ""
                },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Blue,
                        contentColor = Color.White
                    )) {
                    Text("Save")
                }
            }
            Spacer(Modifier.height(20.dp))

            viewModel.students.forEach { (id, text) ->
                Card(colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    modifier = Modifier.fillMaxWidth()
                        .padding(vertical = 4.dp)) {
                    Row(Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically)
                    {
                        Text(
                            text = text,
                            modifier = Modifier.weight(1f)
                                .padding(end = 8.dp)
                        )
                        IconButton(onClick = {
                            isEditing = true
                            editID = id
                            editText = text
                        }) {
                            Icon(Icons.Default.Edit, contentDescription = "Edit",
                                tint = Color.Blue)
                        }

                        IconButton(onClick = {
                            viewModel.deleteStudent(id)
                        })
                        {
                            Icon(Icons.Default.Delete, contentDescription = "Delete",
                                tint = Color.Blue)
                        }
                    }
                }
            }
            if (isEditing) {
                AlertDialog(
                    onDismissRequest = {isEditing = false},
                    title = { Text("Edit Student")},
                    text = {
                        TextField(
                            value = editText,
                            onValueChange = { editText = it },
                            shape = RoundedCornerShape(10.dp)
                        )
                    },
                    confirmButton = {
                        TextButton(onClick = {
                            viewModel.updateStudent(editID, editText)
                            isEditing = false
                        }) {
                            Text("Upadte")
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = {
                            isEditing = false
                        }) {
                            Text("Cancel")
                        }
                    }
                )
            }
        }
    }



}
