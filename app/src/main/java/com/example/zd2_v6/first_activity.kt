package com.example.zd2_v6


import android.os.Bundle
import android.view.View
import android.content.Intent
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.gson.Gson

class first_activity : AppCompatActivity() {
    private val gson = Gson()
    private val PREF_NAME = "app_data"
    private val USER_KEY = "user_json"
    lateinit var passw: EditText
    lateinit var login: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_first)
        login = findViewById(R.id.Login_email)
        passw = findViewById(R.id.Login_password)


    }

    fun Sign(view: View) {
        val email = login.text.toString().trim()
        val password = passw.text.toString().trim()

        // Проверка на пустоту
        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show()
            return
        }

        val prefs = getSharedPreferences(PREF_NAME, MODE_PRIVATE)

        if (prefs.contains(USER_KEY)) {
            // Уже есть сохранённый пользователь — проверяем логин/пароль
            val savedJson = prefs.getString(USER_KEY, null)
            val savedUser = gson.fromJson(savedJson, User::class.java)

            if (savedUser.email == email && savedUser.password == password) {
                // Успешный вход
                Toast.makeText(this, "Вход выполнен!", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, third_activity::class.java)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Пароль не верный", Toast.LENGTH_SHORT).show()
            }
        } else {
            // Первый запуск — регистрируем нового пользователя
            val newUser = User(email, password)
            val json = gson.toJson(newUser)
            prefs.edit().putString(USER_KEY, json).apply()

            Toast.makeText(this, "Аккаунт создан!", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, third_activity::class.java)
            startActivity(intent)
            finish()
        }
    }
}