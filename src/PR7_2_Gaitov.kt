import java.lang.NumberFormatException

fun main() {
    try {
        println("Введите N член арифметической прогрессии")
        var N: Double = readLine()!!.toDouble()

        println("Введите M член арифметической прогрессии (M < N)")
        var M: Double = readLine()!!.toDouble()

        println("Введите шаг арифметической програссии")
        var d: Double = readLine()!!.toDouble()

        if (M < N) {
            var x = ((N-M)/d)+1
            var rez = (M+N)/2 * x
            println("Результат - ${rez}")
        }
        else {
            println("Некорректный ввод данных")
        }
    }
    catch (e:NumberFormatException) {
        println("Введены не числа")
    }
}