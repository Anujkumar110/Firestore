//package com.example.firestore
//
//import android.companion.DeviceId
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.text.input.TransformedText
//import androidx.lifecycle.ViewModel
//
//class StudentViewModel : ViewModel() {
//
//    private val firestoreRepository = FirestoreRepository()
//
//    var students by mutableStateOf<List<Pair<String, String>>>(emptyList())
//
//    private set
//
//    init {
//        getStudents()
//    }
//
//    private fun getStudents() {
//        firestoreRepository.getStudent { updateStudents ->
//            students = updateStudents
//        }
//    }
//
//    fun addStudent(studentText: String) = firestoreRepository.addStudent(studentText)
//
//    fun deleteStudent(id: String) = firestoreRepository.deleteStudent(id)
//
//    fun updateStudent(id: String, newStudentText: String) = firestoreRepository.updateStudent(id, newStudentText)
//}

package com.example.firestore

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.google.firebase.firestore.DocumentChange

class StudentViewModel : ViewModel() {

    private val firestoreRepository = FirestoreRepository()

    var students by mutableStateOf<List<Pair<String, String>>>(emptyList())
        private set

    init {
        getStudents()
    }

    private fun getStudents() {
        firestoreRepository.getStudent { id, name, type ->

            when (type) {

                DocumentChange.Type.ADDED -> {
                    students = students + Pair(id, name)
                }

                DocumentChange.Type.MODIFIED -> {
                    students = students.map {
                        if (it.first == id) Pair(id, name) else it
                    }
                }

                DocumentChange.Type.REMOVED -> {
                    students = students.filter { it.first != id }
                }
            }
        }
    }

    fun addStudent(studentText: String) =
        firestoreRepository.addStudent(studentText)

    fun deleteStudent(id: String) =
        firestoreRepository.deleteStudent(id)

    fun updateStudent(id: String, newStudentText: String) =
        firestoreRepository.updateStudent(id, newStudentText)
}