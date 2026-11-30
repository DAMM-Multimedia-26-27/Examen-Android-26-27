package dam.clase.examenandroid26_27

fun randint(min: Int, max: Int): Int = (min + Math.random() * (max - min + 1)).toInt()

fun gatoRandom() = gatoToRes(randint(0, 3))

fun gatoToRes(gato: Int): Int = when (gato) {
    0 -> R.drawable.gatt1
    1 -> R.drawable.gatt2
    2 -> R.drawable.gatt3
    else -> R.drawable.gatt4
}