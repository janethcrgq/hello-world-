package com.example.hellooworld

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.*

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val title= findViewById<TextView>(R.id.tvTitle)
        val image= findViewById<ImageView>(R.id.imagen_mac)
        val name= findViewById<EditText>(R.id.etName)
        val password= findViewById<EditText>(R.id.etPassword)
        val age= findViewById<EditText>(R.id.etEdad)
        val submit= findViewById<Button>(R.id.btnEnviar)
        val result= findViewById<TextView>(R.id.tvResult)

        submit.setOnClickListener {
            val nameValue= name.text.toString()
            val ageValue= age.text.toString().toInt()

            val resultText= submitInformation(nameValue, ageValue)
            result.text= resultText

            title.text= "Hola ${nameValue}, esta es mi primera app"
        }
    }

    fun submitInformation(name: String, age: Number): String{
        val resultText= "Mi nombre es ${name}, mi edad es ${age}"
        return resultText
    }
}