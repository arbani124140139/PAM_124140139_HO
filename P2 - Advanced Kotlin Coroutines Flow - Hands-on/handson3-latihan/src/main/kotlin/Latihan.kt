import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

class CounterManager {
    // Buat MutableStateFlow dengan nilai awal 0
    private val _count = MutableStateFlow(0)

    // Expose sebagai StateFlow (read-only)
    val count: StateFlow<Int> = _count.asStateFlow()

    fun increment() {
        _count.update { it + 1 }
    }

    fun decrement() {
        // Minimum 0, tidak boleh negatif
        _count.update { maxOf(0, it - 1) }
    }

    fun reset() {
        _count.value = 0
    }
}

fun main() = runBlocking {
    val counter = CounterManager()

    // Collect di background
    val job = launch {
        counter.count.collect { println("Count: $it") }
    }

    delay(100)
    counter.increment() // Count: 1
    delay(100)
    counter.increment() // Count: 2
    delay(100)
    counter.decrement() // Count: 1
    delay(100)
    counter.reset()     // Count: 0
    delay(100)

    job.cancel()
}