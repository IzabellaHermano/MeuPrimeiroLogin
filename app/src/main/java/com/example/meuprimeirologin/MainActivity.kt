package com.example.meuprimeirologin

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {
    // Declaração das variáveis para os componentes da UI
    private lateinit var editTextUsername: EditText
    private lateinit var editTextPassword: EditText
    private lateinit var buttonLogin: Button
    private lateinit var textViewError: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) // Define o layout XML

        // Inicializa os componentes da UI
        editTextUsername = findViewById(R.id.editTextUsername)
        editTextPassword = findViewById(R.id.editTextPassword)
        buttonLogin = findViewById(R.id.buttonLogin)
        textViewError = findViewById(R.id.textViewError)

        // Configura o listener de clique para o botão de login
        buttonLogin.setOnClickListener {
            performLogin() // Chama a função que conterá a lógica de login
        }
        
    }
    private fun isEmailValid(email: String): Boolean {
        val emailPattern = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+"
        return email.matches(emailPattern.toRegex())
    }

    private fun performLogin() {
        val username = editTextUsername.text.toString().trim()
        val password = editTextPassword.text.toString().trim()
        textViewError.text = ""
        textViewError.visibility = View.GONE
        if (username.isEmpty()) {
            textViewError.text = "Por favor, insira seu nome de usuário ou e-mail."
            textViewError.visibility = View.VISIBLE
            editTextUsername.requestFocus()
            return
        }
        if (password.isEmpty()) {
            textViewError.text = "Por favor, insira sua senha."
            textViewError.visibility = View.VISIBLE
            editTextPassword.requestFocus()
            return
        }
        // Verifica formato de e-mail se tiver '@'
        if (username.contains("@") && !isEmailValid(username)) {
            textViewError.text = "E-mail inválido. Verifique o formato."
            textViewError.visibility = View.VISIBLE
            editTextUsername.requestFocus()
            return
        }
        //Verifica tamanho mínimo da senha
        if (password.length < 6) {
            textViewError.text = "A senha deve ter no mínimo 6 caracteres."
            textViewError.visibility = View.VISIBLE
            editTextPassword.requestFocus()
            return
        }
        // Login Simulado
        if (username == "teste" && password == "123456") {
            Toast.makeText(this, "Login bem-sucedido!", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
        } else {
            textViewError.text = "Nome de usuário ou senha inválidos."
            textViewError.visibility = View.VISIBLE
        }
        val textViewForgotPassword = findViewById<TextView>(R.id.textViewForgotPassword)
        textViewForgotPassword.setOnClickListener {
            Toast.makeText(this, "Função de recuperação de senha em desenvolvimento!", Toast.LENGTH_SHORT).show()
        }
    }
}