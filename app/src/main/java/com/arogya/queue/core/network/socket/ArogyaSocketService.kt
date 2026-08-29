package com.arogya.queue.core.network.socket

import io.socket.client.IO
import io.socket.client.Socket
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import org.json.JSONObject
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ArogyaSocketService @Inject constructor() {
    private var socket: Socket? = null

    private val _events = MutableSharedFlow<Pair<String, JSONObject>>(extraBufferCapacity = 10)
    val events: SharedFlow<Pair<String, JSONObject>> = _events.asSharedFlow()

    fun connect(url: String) {
        try {
            socket = IO.socket(url)
            socket?.on(Socket.EVENT_CONNECT) { println("Socket connected") }
            socket?.on("queue_updated") { args -> emitEvent("queue_updated", args[0] as JSONObject) }
            socket?.on("token_called") { args -> emitEvent("token_called", args[0] as JSONObject) }
            socket?.on("bed_updated") { args -> emitEvent("bed_updated", args[0] as JSONObject) }
            socket?.on("emergency_created") { args -> emitEvent("emergency_created", args[0] as JSONObject) }
            socket?.connect()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun emitEvent(name: String, data: JSONObject) {
        _events.tryEmit(Pair(name, data))
    }

    fun disconnect() {
        socket?.disconnect()
        socket = null
    }
}
