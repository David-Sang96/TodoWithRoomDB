package com.example.todoapp

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Entity
data class Todo(
    @PrimaryKey(autoGenerate = true)
    var id : Int = 0,
    var title : String,
    var createdAt : Date
)









/*data class Todo(
    var id : Int,
    var title : String,
    var createdAt : Date
){
    // helper function to format when needed
    fun getFormattedDate(): String {
        val formatter = SimpleDateFormat("hh:mm:a, MM/dd", Locale.getDefault())
        return formatter.format(createdAt)
    }
}

fun getCurrentDateTime(): String {
    val date = Date() // current date & time
    val formatter = SimpleDateFormat("h:mma M/d/yyyy", Locale.getDefault())
    return formatter.format(date) //  -> "7:30PM 8/17/2025"
}

fun getFakeTodos() : List<Todo> {
    return listOf<Todo>(
        Todo(id = 1, title = "First todo", Date()),
        Todo(id = 2, title = "Second todo", Date()),
        Todo(id = 3, title = "This is my third todo", Date()),
        Todo(id = 4, title = "This is my fourth todo so that i can use it in ui.", Date()),
    )
} */
