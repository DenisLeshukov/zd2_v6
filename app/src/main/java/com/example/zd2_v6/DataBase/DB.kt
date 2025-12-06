package com.example.zd2_v6.DataBase
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
@Database(entities = [Practice::class], version = 1, exportSchema = false)
abstract class DB:RoomDatabase() {

    abstract fun practiceDao(): PracticeDao

    companion object {
        @Volatile
        private var INSTANCE: DB? = null

        fun getDatabase(context: Context): DB {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    DB::class.java,
                    "practice_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}