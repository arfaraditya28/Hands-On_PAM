import java.util.Properties

// Hands-on 1: Resource & Packaging — Solusi

fun main() {
    // Ambil resource dari classpath (resource sudah di-package ke .jar).
    val inputStream = object {}.javaClass.classLoader.getResourceAsStream("app.properties")

    val properties = Properties()
    properties.load(inputStream)

    println("Nama aplikasi: ${properties.getProperty("app.name")}")
    println("Versi: ${properties.getProperty("app.version")}")
}
