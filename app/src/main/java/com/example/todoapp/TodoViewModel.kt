package com.example.todoapp

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.Date


class TodoViewModel : ViewModel() {
    //     private var _todoList = MutableLiveData<List<Todo>>()
    val todoDao = MainApplication.todoDatabase.getTodoDao()
    val todoList: LiveData<List<Todo>> = todoDao.getAllTodo()

    //    fun getAllTodo() {
//       _todoList.value = TodoManager.getAllTodo().reversed()
//    }

     fun addTodo(title: String) {
       viewModelScope.launch(Dispatchers.IO) {
           todoDao.addTodo(Todo(title = title, createdAt = Date()))
       }
      // getAllTodo()
    }

     fun deleteTodo(id: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            todoDao.deleteTodo(id)
        }
        // getAllTodo()
    }
}