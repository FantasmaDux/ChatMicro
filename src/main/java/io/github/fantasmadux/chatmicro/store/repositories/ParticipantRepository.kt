package io.github.fantasmadux.chatmicro.store.repositories

import io.github.fantasmadux.chatmicro.store.entities.ParticipantEntity
import io.github.fantasmadux.chatmicro.store.entities.ParticipantTypeEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface ParticipantRepository : JpaRepository<ParticipantEntity?, UUID?> {
    fun findByRefId(refId: UUID): ParticipantEntity?
    fun existsByParticipantType(participantType: ParticipantTypeEntity): Boolean
}
