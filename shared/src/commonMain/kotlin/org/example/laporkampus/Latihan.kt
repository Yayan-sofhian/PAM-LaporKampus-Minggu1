package org.example.laporkampus

import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlin.time.TimeSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlin.random.Random
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

suspend fun fetchUserProfile(userId: String): String {
    delay(1000)
    return "User: John Doe"
}

suspend fun fetchUserPosts(userId: String): String {
    delay(1000)
    return "[Post 1, Post 2, Post 3]"
}

suspend fun latihanAsyncAwait() = coroutineScope {
    val waktuMulai = TimeSource.Monotonic.markNow()

    // Jalankan kedua fungsi secara paralel
    val profile = async { fetchUserProfile("u1") }
    val posts = async { fetchUserPosts("u1") }

    // Tunggu hasil keduanya
    println(profile.await())
    println(posts.await())

    // Hitung waktu proses
    println("Waktu: ${waktuMulai.elapsedNow().inWholeMilliseconds}ms")
}


fun temperatureSensor(): Flow<Int> = flow {
    repeat(10) {
        delay(500)
        val temp = Random.nextInt(20, 40)
        emit(temp)
    }
}

suspend fun latihanOperatorFlow() {
    temperatureSensor()
        .filter { it > 30 }
        .map { "WARNING: Suhu tinggi terdeteksi: ${it}°C" }
        .collect { println(it) }
}


class CounterManager {
    private val _count = MutableStateFlow(0)
    val count: StateFlow<Int> = _count.asStateFlow()

    fun increment() {
        _count.value++
    }

    fun decrement() {
        if (_count.value > 0) {
            _count.value--
        }
    }

    fun reset() {
        _count.value = 0
    }
}

suspend fun latihanStateFlow() = coroutineScope {
    val counter = CounterManager()

    val job = launch {
        counter.count.collect {
            println("Count: $it")
        }
    }

    delay(100)
    counter.increment()

    delay(100)
    counter.increment()

    delay(100)
    counter.decrement()

    delay(100)
    counter.reset()

    delay(100)
    job.cancel()
}