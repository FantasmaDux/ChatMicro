package io.github.pavelshe11.messengermicro.config

import org.apache.kafka.clients.admin.NewTopic
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.kafka.config.TopicBuilder

@Configuration
class KafkaTopicConfig {

    @Bean
    fun messageSendTopic(): NewTopic {
        return TopicBuilder
            .name("event.messenger.send_message.v1")
            .partitions(10) // кафка ставит дефолтное кол-во партиций, но можно установить самому
            .replicas(1)
            .build()
    }

    @Bean
    fun messageReadTopic(): NewTopic {
        return TopicBuilder
            .name("event.messenger.read_message.v1")
            .partitions(10)
            .replicas(1)
            .build()
    }

    @Bean
    fun messageDeleteTopic(): NewTopic {
        return TopicBuilder
            .name("event.messenger.deleted_message.v1")
            .partitions(10)
            .replicas(1)
            .build()
    }
}
