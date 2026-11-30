package dam.clase.examenandroid26_27.lista

class ListaDeLaCompra private constructor() {

    companion object {
        val instance = ListaDeLaCompra()
    }

    val lista: Lista = Lista()

    class Lista() {
        val li = mutableListOf<Elemento>()

        fun annadir(nombre: String, cantidad: Int) {
            li.add(Elemento(nombre, cantidad))
        }

        fun get(i: Int): Elemento = li[i]

        fun length(): Int = li.size
    }

}