// Hands-on 2: Bounded Type Parameter — Solusi

// <T : Comparable<T>> membatasi T harus bisa dibandingkan (upper bound).
fun <T : Comparable<T>> findMax(items: List<T>): T {
    require(items.isNotEmpty()) { "items tidak boleh kosong" }

    var max = items[0]
    for (item in items) {
        if (item.compareTo(max) > 0) max = item
    }
    return max
}

fun main() {
    println(findMax(listOf(3, 7, 2, 9, 4)))          // 9
    println(findMax(listOf(1.5, 2.8, 0.3)))          // 2.8
    println(findMax(listOf("apel", "jeruk", "duku"))) // jeruk
}
