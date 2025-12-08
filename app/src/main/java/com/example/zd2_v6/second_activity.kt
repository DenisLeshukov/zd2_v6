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
import android.widget.ArrayAdapter
import android.widget.Spinner
import com.google.android.material.slider.Slider
import android.widget.AdapterView
import android.widget.TextView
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
        val categorySpinner = findViewById<Spinner>(R.id.categorySpinner)
        val moodSlider = findViewById<Slider>(R.id.moodSlider)

        val categories = listOf(
            "Физическая активность",
            "Интеллектуальное развитие",
            "Эмоциональный рост",
            "Другое"
        )
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categories)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        categorySpinner.adapter = adapter

        categorySpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>,
                view: View?,
                position: Int,
                id: Long
            ) {
                val selectedCategory = parent.getItemAtPosition(position).toString()
                val titleLabel = findViewById<TextView>(R.id.titleLabel)

                when (selectedCategory) {
                    "Физическая активность" -> {
                        titleLabel.text = "Какие упражнения были сделаны?"
                    }

                    "Интеллектуальное развитие" -> {
                        titleLabel.text = "Что нового вы узнали?"
                    }

                    "Эмоциональный рост" -> {
                        titleLabel.text = "Что помогло поработать с эмоциями?"
                    }

                    "Другое" -> {
                        titleLabel.text = "О чём шла речь?"
                    }

                    else -> {
                        titleLabel.text = "Что вы сделали для развития?"
                    }
                }
                buttonSave.setOnClickListener {
                    val title = titleLabel.text.toString()+" - " + samo_txt.text.toString().trim()
                    val description = "Как я расслабился? - " + relax_txt.text.toString().trim()
                    val category = categorySpinner.selectedItem.toString()
                    val mood = moodSlider.value.toInt()


                    if (title.isNotEmpty() && description.isNotEmpty()) {
                        val practice = Practice(
                            samo = title,
                            relax = description,
                            category = category,
                            mood = mood
                        )
                        viewModel.insert(practice)
                        Toast.makeText(this@second_activity, "Сохранено", Toast.LENGTH_SHORT).show()

                    } else {
                        Toast.makeText(this@second_activity, "Заполните все поля", Toast.LENGTH_SHORT).show()
                    }

                }
            }
            override fun onNothingSelected(parent: AdapterView<*>) {
                // Оставь пустым, если не нужно ничего делать
            }
        }
    }







    fun Back(view: View) {

        val intent= Intent(this@second_activity, third_activity::class.java)
        startActivity(intent)
        finish()
    }
}