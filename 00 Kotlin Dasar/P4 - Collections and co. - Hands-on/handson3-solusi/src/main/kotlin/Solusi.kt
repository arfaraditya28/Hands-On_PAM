// Hands-on 3: Sequence vs List (Lazy Evaluation) — Solusi

// List: EAGER — filter memproses seluruh 1 juta data sebelum map.
fun prosesDenganList(data: List<Int>): List<Int> =
    data.filter { it % 2 == 0 }.map { it * it }.take(5)

// Sequence: LAZY — tiap elemen lewat seluruh pipeline sampai 5 hasil terkumpul.
fun prosesDenganSequence(data: List<Int>): List<Int> =
    data.asSequence()
        .filter { it % 2 == 0 }
        .map { it * it }
        .take(5)
        .toList()

fun main() {
    val data = (1..1_000_000).toList()

    val startList = System.currentTimeMillis()
    val hasilList = prosesDenganList(data)
    val waktuList = System.currentTimeMillis() - startList
    println("List  : $hasilList (${waktuList}ms)")

    val startSeq = System.currentTimeMillis()
    val hasilSequence = prosesDenganSequence(data)
    val waktuSequence = System.currentTimeMillis() - startSeq
    println("Sequence: $hasilSequence (${waktuSequence}ms)")
}
