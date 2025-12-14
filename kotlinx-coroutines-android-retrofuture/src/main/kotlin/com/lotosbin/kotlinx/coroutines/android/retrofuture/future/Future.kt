package com.lotosbin.kotlinx.coroutines.android.retrofuture.future

import java9.util.concurrent.CompletableFuture
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

suspend fun <T> CompletableFuture<T>.await(): T = suspendCoroutine<T> { cont ->
    whenComplete { result, exception ->
        if (exception == null) {
            // the future has been completed normally
            cont.resume(result)
        } else {
            // the future has completed with an exception
            cont.resumeWithException(exception)
        }
    }
}
