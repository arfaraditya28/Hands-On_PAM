import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
import kotlin.random.Random

fun temperatureSensor(): Flow<Int> = flow {
    repeat(10) {
        delay(500)
        emit(Random.nextInt(20, 40))
    }
}

fun main() = runBlocking {
    // Rantai operator Flow: saring >30°C, ubah ke pesan, lalu cetak.
    temperatureSensor()
        .filter { it > 30 }
        .map { "⚠️ WARNING: Suhu tinggi terdeteksi: $it°C" }
        .collect { println(it) }
}
