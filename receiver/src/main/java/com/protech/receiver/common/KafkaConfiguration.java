package com.protech.receiver.common;

import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.*;
import org.springframework.kafka.support.serializer.JsonSerializer;

import com.protech.datamodel.common.GenericEvent;

@Configuration
@EnableKafka
public class KafkaConfiguration {

    @Value("${spring.kafka.producer.bootstrap-servers:localhost:9092}")
    private String bootstrap_servers;

    @Bean
    public KafkaAdmin admin() {
        return new KafkaAdmin(producerConfigs());
    }

    @Bean
    public ProducerFactory<String, GenericEvent> producerFactory() {
        return new DefaultKafkaProducerFactory<>(producerConfigs());
    }

    @Bean
    public Map<String, Object> producerConfigs() {
        Map<String, Object> props = new HashMap<>();
        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);
        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrap_servers);
        props.put(ProducerConfig.RETRIES_CONFIG, 0);
        props.put(ProducerConfig.BATCH_SIZE_CONFIG, 16384);
        props.put(ProducerConfig.LINGER_MS_CONFIG, 1);
        props.put(ProducerConfig.BUFFER_MEMORY_CONFIG, 33554432);
        return props;
    }

    @Bean
    public NewTopic genericEvent() {
        return TopicBuilder.name("genericEvent").partitions(4).replicas(1).build();
    }

    @Bean
    public NewTopic coin() {
        return TopicBuilder.name("coin").partitions(4).replicas(1).build();
    }

    @Bean
    public NewTopic globalMarket() {
        return TopicBuilder.name("globalMarket").partitions(4).replicas(1).build();
    }

    @Bean
    public NewTopic trendingCoin() {
        return TopicBuilder.name("trendingCoin").partitions(4).replicas(1).build();
    }

    @Bean
    public KafkaTemplate<String, GenericEvent> kafkaTemplate() {
        KafkaTemplate<String, GenericEvent> template = new KafkaTemplate<String, GenericEvent>(producerFactory());
        return template;
    }
}
