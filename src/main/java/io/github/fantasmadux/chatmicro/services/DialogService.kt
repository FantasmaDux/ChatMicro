package io.github.fantasmadux.chatmicro.services

import io.github.fantasmadux.chatmicro.api.dto.response.DialogPageDto
import io.github.fantasmadux.chatmicro.store.enums.CursorDestinationType
import java.util.*

interface DialogService {
    fun getDialogs(accountId: UUID, keyword: String?, cursor: String?, pageSize: Int, cursorDestination: CursorDestinationType): DialogPageDto
}