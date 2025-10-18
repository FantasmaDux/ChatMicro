package io.github.pavelshe11.messengermicro.config

import org.apache.kafka.clients.admin.NewTopic
import org.slf4j.LoggerFactory
import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.boot.context.properties.ConfigurationPropertiesScan
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.kafka.config.TopicBuilder

@Configuration
@ConfigurationProperties(prefix = "app.kafka")
@ConfigurationPropertiesScan
data class KafkaTopicConfig(
    var topics: Map<String, String> = mutableMapOf(),
    var partitions: Map<String, Int> = mutableMapOf(),

) {
    companion object {
        private val log = LoggerFactory.getLogger(KafkaTopicConfig::class.java)
    }

    @Bean
    fun kafkaTopics(): List<NewTopic> {
        return listOf(
            createTopic("message-send"),
            createTopic("message-read"),
            createTopic("message-delete"),
            createTopic("message-update"),
            createTopic("user-status"),
            createTopic("user-auth")
        )
    }
    private fun createTopic(topicKey: String): NewTopic {
        val topicName = topics[topicKey]
            ?: throw IllegalArgumentException("Топик $topicKey не найден в конфиге")
        val partitionCount = partitions[topicKey] ?: 1

        return TopicBuilder
            .name(topicName)
            .partitions(partitionCount)
            .replicas(1)
            .build()
    }
}
