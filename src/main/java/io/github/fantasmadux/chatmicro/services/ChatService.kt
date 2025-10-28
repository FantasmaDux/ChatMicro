package io.github.fantasmadux.chatmicro.services

import io.github.fantasmadux.chatmicro.api.dto.request.ChatCreationRequestDto
import io.github.fantasmadux.chatmicro.api.dto.request.ChatDeletingRequestDto
import io.github.fantasmadux.chatmicro.api.dto.response.ChatCreationResponseDto
import java.util.*

interface ChatService {
    fun createChat(request: ChatCreationRequestDto, accountId: UUID): ChatCreationResponseDto
    fun deleteChats(request: ChatDeletingRequestDto)
}