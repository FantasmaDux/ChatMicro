package io.github.fantasmadux.chatmicro.api.dto

import io.github.fantasmadux.chatmicro.store.enums.MessageStatusType
import java.time.Instant
import java.util.UUID

data class DialogDto(
    val chatRoomId: UUID,
    val lastMessage: MessageDto?
)

data class MessageDto(
    val id: UUID,
    val text: String,
    val senderId: UUID,
    val chatId: UUID,
    val sendingTime: Instant,
    val status: MessageStatusType,
    val isDraft: Boolean,
    val replyToMessageId: UUID?,
)