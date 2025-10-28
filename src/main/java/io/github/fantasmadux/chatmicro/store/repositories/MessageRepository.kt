package io.github.fantasmadux.chatmicro.store.repositories

import io.github.fantasmadux.chatmicro.store.entities.MessageEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface MessageRepository : JpaRepository<MessageEntity, UUID> {
}