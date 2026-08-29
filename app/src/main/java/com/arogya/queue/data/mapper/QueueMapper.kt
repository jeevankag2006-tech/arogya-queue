package com.arogya.queue.data.mapper

import com.arogya.queue.data.local.entity.QueueTokenEntity
import com.arogya.queue.domain.model.QueueToken
import com.arogya.queue.domain.model.TokenStatus

fun QueueToken.toEntity(): QueueTokenEntity {
    return QueueTokenEntity(
        tokenNumber = tokenNumber,
        patientId = patientId,
        department = department,
        position = position,
        estimatedWaitMinutes = estimatedWaitMinutes,
        status = status.name
    )
}

fun QueueTokenEntity.toDomain(): QueueToken {
    return QueueToken(
        tokenNumber = tokenNumber,
        patientId = patientId,
        department = department,
        position = position,
        estimatedWaitMinutes = estimatedWaitMinutes,
        status = TokenStatus.valueOf(status)
    )
}
