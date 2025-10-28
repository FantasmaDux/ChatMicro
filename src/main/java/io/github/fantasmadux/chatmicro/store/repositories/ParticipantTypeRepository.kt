package io.github.fantasmadux.chatmicro.store.repositories

import io.github.fantasmadux.chatmicro.store.entities.ParticipantTypeEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface ParticipantTypeRepository : JpaRepository<ParticipantTypeEntity?, UUID?> {
    fun findByTypeName(type: String): ParticipantTypeEntity?
}
