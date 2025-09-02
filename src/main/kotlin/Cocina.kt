import kotlinx.coroutines.*;

suspend fun preparar(){
    delay(3000)
    println("Preparando la mesa...")
}

fun main() = runBlocking {
    println("Iniciando cocina inteligente...")

    val scope = CoroutineScope(Dispatchers.Default)

    scope.launch {
        delay(2000)
        println("Cocinando el arroz")
    }

    scope.launch {
        delay(1500)
        println("Preparando las papitas")
    }

    scope.launch {
        delay(1000)
        println("Preparando jugo")
    }

    preparar()

    println("Cocina completa")
}