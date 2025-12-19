package com.protech.receiver;

import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hivemq.client.mqtt.MqttClient;
import com.hivemq.client.mqtt.datatypes.MqttQos;
import com.hivemq.client.mqtt.mqtt5.Mqtt5BlockingClient;
import com.protech.datamodel.common.GenericEvent;

import jakarta.annotation.PostConstruct;

import static java.nio.charset.StandardCharsets.UTF_8;

@Component
public class MqttDeliveryHandler implements DeliveryHandler {

    private Mqtt5BlockingClient mqtt5BlockingClient;

    ObjectMapper mapper = new ObjectMapper();

    final String host = "cb191d0f0ccb41159a360ccdedf0c5f5.s2.eu.hivemq.cloud";
    final String username = "dileepkotte45298";
    final String password = "Santhi@123";

    @PostConstruct
    public void init() {
        mqtt5BlockingClient = MqttClient.builder()
                .useMqttVersion5()
                .serverHost(host)
                .serverPort(8883)
                .sslWithDefaultConfig()
                .buildBlocking();

        mqtt5BlockingClient.connectWith()
                .simpleAuth()
                .username(username)
                .password(UTF_8.encode(password))
                .applySimpleAuth()
                .send();
    }

    @Override
    public void delivery(String topic, GenericEvent payload) {
        try {
            mqtt5BlockingClient.publishWith()
                    .topic("coin")
                    .qos(MqttQos.AT_LEAST_ONCE)
                    .payload(mapper.writeValueAsString(payload).toString().getBytes())
                    .send();
        } catch (JsonProcessingException e) {

        }

    }

}
