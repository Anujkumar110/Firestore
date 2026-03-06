package com.example.firestore

import android.R.attr.id
import androidx.compose.runtime.snapshotFlow
import com.google.firebase.Firebase
import com.google.firebase.firestore.DocumentChange
import com.google.firebase.firestore.FirebaseFirestore
import android.R.attr.text
import org.w3c.dom.Text

class FirestoreRepository {

    private val db = FirebaseFirestore.getInstance().collection("student")

    fun addStudent(text: String) {
        if (text.isNotBlank()) {
            db.add(mapOf("text" to text))
        }
    }

    fun getStudent(onResult: (String, String, DocumentChange.Type) -> Unit) {

        db.addSnapshotListener { snapshot, error ->

            if (error != null || snapshot == null) return@addSnapshotListener

            for (i in snapshot.documentChanges) {

                val id = i.document.id
                val text = i.document.getString("text") ?: ""

                when (i.type) {

                    DocumentChange.Type.ADDED -> {
                        onResult(id, text, DocumentChange.Type.ADDED)
                    }

                    DocumentChange.Type.MODIFIED -> {
                        onResult(id, text, DocumentChange.Type.MODIFIED)
                    }

                    DocumentChange.Type.REMOVED -> {
                        onResult(id, text, DocumentChange.Type.REMOVED)
                    }
                }
            }
        }
    }

    fun updateStudent(id: String, newText: String) {
        db.document(id).set(newText)
    }

    fun deleteStudent(id: String) {
        db.document(id).delete()
    }
}