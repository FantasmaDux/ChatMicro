package io.github.fantasmadux.chatmicro.services

import io.github.fantasmadux.chatmicro.api.dto.request.MessageDeletingRequestDto
import io.github.fantasmadux.chatmicro.api.dto.request.MessageSendingRequestDto
import java.util.UUID

interface MessageService {
    fun sendMessage(request: MessageSendingRequestDto, accountId: UUID)
    fun deleteMessage(request: MessageDeletingRequestDto)
}