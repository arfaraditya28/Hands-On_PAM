// Hands-on 3: Producer-Consumer dengan BlockingQueue — Solusi
import java.util.concurrent.LinkedBlockingQueue
import kotlin.concurrent.thread

const val PESAN_SELESAI = "SELESAI"

fun main() {
    // LinkedBlockingQueue: put()/take() memblokir sehingga thread aman berkomunikasi.
    val queue = LinkedBlockingQueue<String>()

    val producer = thread {
        for (i in 1..5) {
            val pesan = "Pesan #$i"
            queue.put(pesan)
            println("[Producer] mengirim: $pesan")
            Thread.sleep(200)
        }
        // Sentinel value menandakan producer selesai.
        queue.put(PESAN_SELESAI)
    }

    val consumer = thread {
        while (true) {
            val pesan = queue.take()
            if (pesan == PESAN_SELESAI) break
            println("[Consumer] menerima: $pesan")
        }
    }

    producer.join()
    consumer.join()
    println("Selesai!")
}
