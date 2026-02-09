import java.lang.NumberFormatException

fun main() {
    try {
        println("Введите число a")
        var a: Double = readLine()!!.toDouble()

        println("Введите число b")
        var b: Double = readLine()!!.toDouble()

        println("Введите число c")
        var c: Double = readLine()!!.toDouble()

        var p = (a+b+c)/3

        var q = Math.pow(a*b*c, (1.0-3.0))

        println("Среднее арифметическое - %.2f".format(p))
        println("Среднее геометрическое - %.2f".format(q))

    } catch (e: NumberFormatException) {
        println("Введены не числа")
    }
}