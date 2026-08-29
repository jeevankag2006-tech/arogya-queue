package com.arogya.queue.domain.model

data class Medicine(
    val id: String,
    val name: String,
    val genericName: String,
    val stock: Int,
    val unit: String,
    val status: InventoryStatus
)

enum class InventoryStatus {
    NORMAL, LOW, CRITICAL, OUT_OF_STOCK
}
