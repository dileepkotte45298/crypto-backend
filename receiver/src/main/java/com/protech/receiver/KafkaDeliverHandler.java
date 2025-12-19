package com.protech.receiver;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;

import com.protech.datamodel.common.GenericEvent;

@Component
public class KafkaDeliverHandler implements DeliveryHandler {

    private final Logger logger = LoggerFactory.getLogger(ReceiverApplication.class);

    @Autowired
    KafkaTemplate<String, GenericEvent> template;

    @Override
    public void delivery(String topic, GenericEvent payload) {
        MessageBuilder<GenericEvent> msgPayloadBuilder = MessageBuilder.withPayload(payload)
                .setHeader(KafkaHeaders.TOPIC, topic);
        switch (topic) {
            case "coin":
                msgPayloadBuilder.setHeader(
                        KafkaHeaders.KEY, "coin");
                break;
            case "globalMarket":
                msgPayloadBuilder.setHeader(
                        KafkaHeaders.KEY, "globalMarket");
                break;
            case "trendingCoin":
                msgPayloadBuilder.setHeader(KafkaHeaders.KEY, "trendingCoin");
        }
        template.send(msgPayloadBuilder.build());
    }
}
