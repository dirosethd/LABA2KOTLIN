fun main() {
    print("Введите число N: ")
    val N = readLine()?.toIntOrNull() ?: 1000

    val pairs = findAmicablePairs(N)

    println("Дружественные пары до $N:")
    pairs.forEach { (a, b) ->
        println("$a и $b")
    }
}

fun findAmicablePairs(N: Int): List<Pair<Int, Int>> {
    val pairs = mutableListOf<Pair<Int, Int>>()

    for (a in 2..N) {
        val b = sumOfDivisors(a)
        if (b > a && b <= N && sumOfDivisors(b) == a) {
            pairs.add(a to b)
        }
    }

    return pairs
}

fun sumOfDivisors(n: Int): Int {
    var sum = 0
    for (i in 1 until n) {
        if (n % i == 0) {
            sum += i
        }
    }
    return sum
}