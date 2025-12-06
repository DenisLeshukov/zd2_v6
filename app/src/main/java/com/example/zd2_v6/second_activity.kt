package com.example.zd2_v6

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.zd2_v6.DataBase.Practice
import com.example.zd2_v6.DataBase.ViewModel
import android.view.View

class second_activity : AppCompatActivity() {

    private lateinit var viewModel: ViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_second)


        viewModel = ViewModelProvider(
            this,
            ViewModelProvider.AndroidViewModelFactory(application)
        )[ViewModel::class.java]

        val samo_txt = findViewById<EditText>(R.id.samo)
        val relax_txt = findViewById<EditText>(R.id.relax)
        val buttonSave = findViewById<Button>(R.id.btn)

        buttonSave.setOnClickListener {
            val title = "Что я сделал? - "+samo_txt.text.toString().trim()
            val description = "Как я расслабился? - "+ relax_txt.text.toString().trim()

            if (title.isEmpty() || description.isEmpty()) {
                Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }


            viewModel.insert(Practice(samo = title, relax = description))
            Toast.makeText(this, "Сохранено", Toast.LENGTH_SHORT).show()


        }
    }

    fun Back(view: View) {

        val intent= Intent(this@second_activity, third_activity::class.java)
        startActivity(intent)
        finish()
    }
}