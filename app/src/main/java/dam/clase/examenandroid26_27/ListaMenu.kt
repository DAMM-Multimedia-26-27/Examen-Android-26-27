package dam.clase.examenandroid26_27

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import dam.clase.examenandroid26_27.lista.ListaDeLaCompra

class ListaMenu : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_lista_menu)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //TODO("Ejercicio 1")
        val textNombre = findViewById<EditText>(R.id.editNombre)
        val textCantidad = findViewById<EditText>(R.id.editCantidad)

        findViewById<Button>(R.id.bAnnadeElemento).setOnClickListener {
            ListaDeLaCompra.instance.lista.annadir(
                textNombre.text.toString(),
                Integer.parseInt(textCantidad.text.toString()))
        }

        findViewById<Button>(R.id.bVerLista).setOnClickListener {
            val intent = Intent(this, ListaVer::class.java)
            startActivity(intent)
        }
    }
}