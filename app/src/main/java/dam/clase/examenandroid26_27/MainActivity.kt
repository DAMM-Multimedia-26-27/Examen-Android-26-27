package dam.clase.examenandroid26_27

import android.content.Intent
import android.media.Image
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private var gato = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<Button>(R.id.bGestionLista).setOnClickListener {
            val intent = Intent(this, ListaMenu::class.java)
            startActivity(intent)
        }

        findViewById<Button>(R.id.bBoveda).setOnClickListener {
            val intent = Intent(this, BovedaActivity::class.java)
            startActivity(intent)
        }

        findViewById<ImageView>(R.id.gatoMain).setOnClickListener {
            val intent = Intent(this, GatoGrande::class.java)
            intent.putExtra("gato", gato)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        //TODO("Ejercicio 3")
        gato = randint(0, 3)
        findViewById<ImageView>(R.id.gatoMain)
            .setImageDrawable(
                AppCompatResources.getDrawable(
                    this, gatoToRes(gato)))
    }
}