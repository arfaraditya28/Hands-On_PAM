// Hands-on 1: Race Condition — Solusi
import kotlin.concurrent.thread

class Counter {
    private var c = 0

    // synchronized menjamin operasi baca-ubah-tulis atomik antar thread.
    @Synchronized
    fun increment() {
        c++
    }

    @Synchronized
    fun value(): Int = c
}

fun main() {
    val counter = Counter()
    val iterasi = 100_000

    val t1 = thread { repeat(iterasi) { counter.increment() } }
    val t2 = thread { repeat(iterasi) { counter.increment() } }

    t1.join()
    t2.join()

    println("Hasil akhir: ${counter.value()} (seharusnya ${iterasi * 2})")
}
