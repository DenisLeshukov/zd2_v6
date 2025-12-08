package com.example.zd2_v6.DataBase

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "practice_table")
data class Practice(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val samo: String,
    val relax: String,
    val category: String,
    val mood: Int
)