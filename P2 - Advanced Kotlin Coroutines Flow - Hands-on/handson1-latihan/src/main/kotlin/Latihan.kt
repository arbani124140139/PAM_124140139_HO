import kotlinx.coroutines.*

suspend fun fetchUserProfile(userId: String): String {
    delay(1000) // Simulasi network delay
    return "User: John Doe"
}

suspend fun fetchUserPosts(userId: String): List<String> {
    delay(800) // Simulasi network delay
    return listOf("Post 1", "Post 2", "Post 3")
}

fun main() = runBlocking {
    val startTime = System.currentTimeMillis()

    // TODO 1: Jalankan keduanya secara PARALEL dengan async
    val profileDeferred = async { fetchUserProfile("123") }
    val postsDeferred = async { fetchUserPosts("123") }

    // TODO 2: Tunggu kedua hasil dengan await(), lalu tampilkan
    val profile = profileDeferred.await()
    val posts = postsDeferred.await()

    println("Profile: $profile")
    println("Posts: $posts")

    val endTime = System.currentTimeMillis()
    // TODO 3: Hasilnya sekitar 1000ms
    println("Waktu: ${endTime - startTime}ms")
}