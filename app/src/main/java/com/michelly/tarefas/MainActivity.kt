package com.michelly.tarefas

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editTitulo = findViewById<EditText>(R.id.editTitulo)
        val btnAdicionar = findViewById<Button>(R.id.btnAdicionar)
        val txtErro = findViewById<TextView>(R.id.txtErro)
        val listaTarefas = findViewById<LinearLayout>(R.id.listaTarefas)

        btnAdicionar.setOnClickListener {
            val titulo = editTitulo.text.toString().trim()
            if (titulo.isEmpty()) {
                txtErro.visibility = View.VISIBLE
                return@setOnClickListener
            }

            txtErro.visibility = View.GONE

            val tarefa = CheckBox(this).apply {
                text = titulo
                textSize = 18f
            }
            listaTarefas.addView(tarefa)
            editTitulo.text.clear()
        }
    }
}
