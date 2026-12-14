package com.scrumdapp.stompservice.checkpoints.dto

import com.scrumdapp.pkgs.kafka.messages.checkpoints.CheckpointUpdatedV1

data class CheckpointUpdatedEvent(
    val id: Long,
    val groupUser: Long,
    val sessionId: Long,
    val presence: Presence?,
    val stars: Int?,
    val comment: String?,
    val impediment: String?,
) {
    companion object {
        fun fromMessage(msg: CheckpointUpdatedV1): CheckpointUpdatedEvent {
            return CheckpointUpdatedEvent(
                msg.checkpointId,
                msg.userId,
                msg.sessionId,
                if (msg.presence != null) Presence.fromCode(msg.presence!!) else null,
                msg.stars,
                msg.comment,
                msg.impediment
            )
        }
    }
}

enum class Presence(val code: Int) {
    ON_TIME(1),
    ABSENT(2),
    LATE(3),
    VERIFIED_LATE(4),
    VERIFIED_ABSENT(5),
    ONLINE(6),
    SICK(7);

    companion object {
        val names by lazy { entries.map { it.code } }
        fun fromCode(code: Int): Presence? = entries.find { it.code == code }
        fun fromString(value: String?): Presence? = value?.let { valueOf(value) }
    }
}
