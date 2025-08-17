package com.example.todoapp.db

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.todoapp.Todo

@Dao
interface TodoDao {
  // make the room db understand that what all these functions gonna do

    @Query("SELECT * FROM TODO")
    fun getAllTodo () : LiveData<List<Todo>>

//    “This function may take time. You must call it inside a coroutine (background thread).”
    @Insert
   suspend fun addTodo ( todo : Todo)

//“This function may take time. You must call it inside a coroutine (background thread).”
    @Query("DELETE FROM TODO where id = :id")
    suspend fun deleteTodo (id : Int )
}
