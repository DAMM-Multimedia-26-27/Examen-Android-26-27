package dam.clase.examenandroid26_27

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class GatoGrande : AppCompatActivity() {

    val listaMensajes = listOf(
        "Hola buenos días",
        "Que difícil son los intents",
        "Quiero mi 10",
        "Este gato es monísimo"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_gato_grande)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val gato = intent.extras?.getInt("gato") ?: 0
        val gatoRes = gatoToRes(gato)
        val draw = AppCompatResources.getDrawable(this, gatoRes)
        findViewById<ImageView>(R.id.gatoGrande).setImageDrawable(draw)
    }

    override fun onResume() {
        super.onResume()
        val posAleatoria = randint(0, listaMensajes.size - 1)
        findViewById<TextView>(R.id.textRandom)
            .text = listaMensajes[posAleatoria]
    }
}