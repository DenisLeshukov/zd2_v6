package com.example.zd2_v6

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class third_activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_third)

    }

    fun Spis(view: View) {
        val intent= Intent(this@third_activity, fourth_activity::class.java)
        startActivity(intent)
        finish()
    }
    fun Form(view: View) {

        val intent= Intent(this@third_activity, second_activity::class.java)
        startActivity(intent)
        finish()
    }
}