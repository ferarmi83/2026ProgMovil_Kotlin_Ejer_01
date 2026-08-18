//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    var opcion: Int
    do {
        println("============")
        println("    MENU    ")
        println("============")
        println("1) Ejercicio 1")
        println("2) Ejercicio 2")
        println("3) Ejercicio 3")
        println("9) Salir")
        println("Seleccione una opción: ")
        opcion = readLine()!!.toInt()
        when (opcion) {
            1 -> Ejercicio_1()
            2 -> Ejercicio_2()
            3 -> Ejercicio_3()
        }
    }
    while (opcion != 9)
}

fun Ejercicio_1() {
    var antiguedad: Int
    var smn: Double
    println("Antiguedad: ")
    antiguedad = readLine()!!.toInt()
    println("SMN: ")
    smn = readLine()!!.toDouble()
    Bono(antiguedad, smn)
}

fun Bono(antiguedad: Int, smn: Double) {
    var porcentaje: Double
    var monto: Double
    when (antiguedad) {
        in 0..2 -> porcentaje= 0.0
        in 3..5 -> porcentaje= 5.0
        in 6..8 -> porcentaje= 11.0
        in 9..11 -> porcentaje= 18.0
        in 12..15 -> porcentaje= 26.0
        in 16..20 -> porcentaje= 34.0
        in 21..25 -> porcentaje= 42.0
        else -> porcentaje= 50.0
    }
    monto = smn*3*porcentaje/100.0
    println("El porcentaje es $porcentaje%")
    println("El monto es $monto")
    println("Presione una tecla para continuar...")
    readLine()
}

fun Ejercicio_2() {
    var anos: Int
    var monto: Double
    var interes: Double
    println("Años: ")
    anos = readLine()!!.toInt()
    println("Monto: ")
    monto = readLine()!!.toDouble()
    println("Interés: ")
    interes= readLine()!!.toDouble()
    PlazoFijo(anos,monto,interes)
}

fun PlazoFijo(anos: Int, monto: Double, interes: Double) {
    println("Año 0 Monto ${"%.2f".format(monto)}")
    var montoActual: Double = monto
    for (i in 1..anos)
    {
        montoActual = montoActual + montoActual* interes/100.0
        println("Año $i Monto ${"%.2f".format(montoActual)}")
    }
    println("Presione una tecla para continuar...")
    readLine()
}

fun Ejercicio_3() {
    var n: Int

    println("Elementos: ")
    n = readLine()!!.toInt()
    var ser = IntArray(n)
    ser = serie(n);
    mostrarSerie(n,ser)
}

fun serie(n: Int): IntArray {
    var res= IntArray(n)
    res[0]=0
    res[1]=1
    for (i in 2..n-1)
    {
        if (i%2==0)
            res[i]= res[i-2]+4
        else
            res[i]=res[i-2]*2
    }
    return res
}

fun mostrarSerie(n:Int, vec: IntArray)
{
    for (i in 0..n-1)
    {
        println("Serie[$i]: ${vec[i]}")
    }
    println("Presione una tecla para continuar...")
    readLine()
}
