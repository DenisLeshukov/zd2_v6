package com.example.zd2_v6

import android.view.View
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import com.example.zd2_v6.DataBase.ViewModel
import com.example.zd2_v6.DataBase.Adapter
class fourth_activity : AppCompatActivity() {

    private lateinit var viewModel: ViewModel
    private lateinit var adapter: Adapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_fourth)


        val recyclerView = findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.recyclerView)
        adapter = Adapter()
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        viewModel = ViewModelProvider(
            this,
            ViewModelProvider.AndroidViewModelFactory(application)
        )[ViewModel::class.java]


        lifecycleScope.launch {
            viewModel.allPractices.collect { list ->

                adapter.updateList(list)
            }
        }
    }

    fun Back(view: View) {


        val intent= Intent(this@fourth_activity, third_activity::class.java)
        startActivity(intent)
        finish()


    }
}