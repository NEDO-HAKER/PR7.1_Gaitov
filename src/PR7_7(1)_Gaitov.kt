
fun main() {
    try {
        println("Введите число x")
        var x: Double = readLine()!!.toDouble()

        println("Введите число y")
        var y: Double = readLine()!!.toDouble()

        println("Введите число z")
        var z: Double = readLine()!!.toDouble()

        var a = (Math.sqrt(Math.abs(x-1)) - Math.pow(Math.abs(y), (1.0/3.0))) / (1+(Math.pow(x, 2.0)/2 + Math.pow(y, 2.0)/2))

        var b = x * Math.abs(Math.atan(z) + Math.pow(Math.E, -(x+3)))

        println("a = %.2f.".format(a))
        println("b = %.2f.".format(b))

    } catch (e: NumberFormatException) {
        println("Введены не числа")
    }
}