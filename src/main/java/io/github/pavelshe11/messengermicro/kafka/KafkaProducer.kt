package io.github.pavelshe11.messengermicro.kafka

import org.slf4j.LoggerFactory
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.stereotype.Service

@Service
class KafkaProducer (
    private val kafkaTemplate: KafkaTemplate<String, String>

) {

    companion object {
        private val log = LoggerFactory.getLogger(KafkaProducer::class.java)
    }

    // метод отправки сообщения в kafka
    fun send(topic: String, key: String, message: String) {
        log.info("Отправлено сообщение $message в топик: $topic с ключом $key")
        kafkaTemplate.send(topic, key, message)
    }

    fun send(topic: String, message: String) {
        log.info("Отправлено сообщение в топик: $topic без ключа")
        kafkaTemplate.send(topic, message)
    }
}