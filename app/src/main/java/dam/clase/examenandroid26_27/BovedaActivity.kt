package dam.clase.examenandroid26_27

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class BovedaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_boveda)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        var mensaje = ""
        val texto = findViewById<TextView>(R.id.textResultado)

        findViewById<Button>(R.id.bX).setOnClickListener {
            mensaje += "X"
            if (mensaje.length >= 5) {
                if (mensaje == "XYZZY") {
                    texto.text = "MENSAJE SECRETO"
                    texto.setTextColor(Color.GREEN)
                } else {
                    mensaje = ""
                }
            }
        }
        findViewById<Button>(R.id.bY).setOnClickListener {
            mensaje += "Y"
            if (mensaje.length >= 5) {
                if (mensaje == "XYZZY") {
                    texto.text = "MENSAJE SECRETO"
                    texto.setTextColor(getColor(R.color.green))
                } else {
                    mensaje = ""
                }
            }
        }
        findViewById<Button>(R.id.bZ).setOnClickListener {
            mensaje += "Z"
            if (mensaje.length >= 5) {
                if (mensaje == "XYZZY") {
                    texto.text = "MENSAJE SECRETO"
                    texto.setTextColor(Color.GREEN)
                } else {
                    mensaje = ""
                }
            }
        }
    }
}