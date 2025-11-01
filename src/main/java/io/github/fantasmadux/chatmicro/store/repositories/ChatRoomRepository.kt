package io.github.fantasmadux.chatmicro.store.repositories

import io.github.fantasmadux.chatmicro.store.entities.ChatRoomEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface ChatRoomRepository : JpaRepository<ChatRoomEntity, UUID?>
