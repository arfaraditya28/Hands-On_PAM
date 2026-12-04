// Hands-on 3: Structured Concurrency & Cancellation — Solusi
import kotlinx.coroutines.*

class DownloadManager(private val scope: CoroutineScope) {
    // child coroutine dari scope — ikut batal jika scope/parent-nya dibatalkan.
    fun downloadFile(name: String, durationMs: Long): Job =
        scope.launch {
            delay(durationMs)
            println("$name selesai di-download")
        }
}

fun main() = runBlocking {
    // parent Job + scope turunannya; cancel() parent = batal semua child.
    val parentJob = Job()
    val scope = CoroutineScope(parentJob)

    val manager = DownloadManager(scope)

    manager.downloadFile("foto.jpg", 1000)
    manager.downloadFile("video.mp4", 3000)
    manager.downloadFile("dokumen.pdf", 1500)

    delay(1200)

    println("Membatalkan sisa download...")
    parentJob.cancel()

    delay(2000)
    println("Selesai.")
}
