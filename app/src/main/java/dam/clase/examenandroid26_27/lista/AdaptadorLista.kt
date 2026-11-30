package dam.clase.examenandroid26_27.lista

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.content.res.AppCompatResources
import androidx.recyclerview.widget.RecyclerView
import dam.clase.examenandroid26_27.R

class AdaptadorLista : RecyclerView.Adapter<AdaptadorLista.ElementoLista>() {

    private val lista = ListaDeLaCompra.instance.lista

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ElementoLista {
        val contexto = parent.context;
        val inflador = contexto.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val vista = inflador.inflate(R.layout.tarjeta, parent, false)
        return ElementoLista(vista, contexto)
    }

    override fun onBindViewHolder(
        holder: ElementoLista,
        position: Int
    ) {
        TODO("Ejercicio 1")
    }

    override fun getItemCount(): Int {
        return lista.length()
    }


    class ElementoLista(itemView: View, val context: Context) :  RecyclerView.ViewHolder(itemView) {
        init {
            val layout = itemView.findViewById<LinearLayout>(R.id.base_tarjeta)
            TODO("Ejercicio 1")
        }
    }
}