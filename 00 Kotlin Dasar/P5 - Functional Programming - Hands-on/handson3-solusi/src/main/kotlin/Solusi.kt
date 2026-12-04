// Hands-on 3: Closure — Counter Factory — Solusi

fun makeCounter(): () -> Int {
    // `count` ditangkap (captured) oleh closure di bawah.
    var count = 0
    // Lambda mengingat & memutasi count walau sudah keluar scope makeCounter.
    return { ++count }
}

fun main() {
    val counterA = makeCounter()
    val counterB = makeCounter()

    println(counterA()) // 1
    println(counterA()) // 2
    println(counterA()) // 3

    println(counterB()) // 1 (independen dari counterA)
    println(counterB()) // 2
}
