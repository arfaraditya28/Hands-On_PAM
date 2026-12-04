// Hands-on 3: Variance — declaration-site "out" — Solusi

open class Animal(val name: String)
class Cat(name: String) : Animal(name)

// `out` = covariance: T hanya diproduksi, sehingga Container<Cat>
// menjadi subtipe Container<Animal>.
interface Container<out T> {
    fun get(): T
}

class CatContainer(private val cat: Cat) : Container<Cat> {
    override fun get(): Cat = cat
}

fun printAnimalName(container: Container<Animal>) {
    println("Nama hewan: ${container.get().name}")
}

fun main() {
    val catContainer: Container<Cat> = CatContainer(Cat("Whiskers"))
    printAnimalName(catContainer)
}
