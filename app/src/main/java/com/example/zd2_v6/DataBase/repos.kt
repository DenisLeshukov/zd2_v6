package com.example.zd2_v6.DataBase
import kotlinx.coroutines.flow.Flow
class repos(private val practiceDao: PracticeDao) {

    val allPractices: Flow<List<Practice>> = practiceDao.getAllPractices()

    suspend fun insert(practice: Practice) {
        practiceDao.insert(practice)
    }
}