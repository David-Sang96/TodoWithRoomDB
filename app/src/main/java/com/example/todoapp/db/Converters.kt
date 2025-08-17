package com.example.todoapp.db

import androidx.room.TypeConverter
import java.util.Date

class Converters {

    @TypeConverter // <- annotation
    fun fromDate(date : Date) : Long{
        return  date.time
    }

    @TypeConverter // <- annotation
    fun toDate( time : Long) : Date{
         return Date(time)
    }

}