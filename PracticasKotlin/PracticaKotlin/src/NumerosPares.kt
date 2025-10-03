fun main() {
    println("Ingresa un nuemro n: ")
    val n = readln().toInt()

    for (i in 1..n) {

        if (i % 2 == 0) {
            println(i)
        }
    }
}