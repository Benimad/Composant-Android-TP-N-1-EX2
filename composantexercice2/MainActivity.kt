package com.example.composantexercice2


import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var editTextName: EditText
    private lateinit var buttonGreet: Button
    private lateinit var textViewWelcome: TextView

    companion object {
        private const val KEY_NAME = "key_name"
        private const val KEY_WELCOME_MESSAGE = "key_welcome_message"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editTextName = findViewById(R.id.editTextName)
        buttonGreet = findViewById(R.id.buttonGreet)
        textViewWelcome = findViewById(R.id.textViewWelcome)

        buttonGreet.setOnClickListener {
            val name = editTextName.text.toString()
            val welcomeMessage = "Bienvenue, $name !"
            textViewWelcome.text = welcomeMessage
        }

        if (savedInstanceState != null) {
            editTextName.setText(savedInstanceState.getString(KEY_NAME))
            textViewWelcome.text = savedInstanceState.getString(KEY_WELCOME_MESSAGE)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString(KEY_NAME, editTextName.text.toString())
        outState.putString(KEY_WELCOME_MESSAGE, textViewWelcome.text.toString())
    }
}
