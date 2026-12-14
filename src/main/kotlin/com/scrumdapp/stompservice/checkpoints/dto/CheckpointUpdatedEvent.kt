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

