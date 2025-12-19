package com.protech.webserver.kafkaListeners;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.protech.datamodel.coin_model.Coin;
import com.protech.webserver.repository.CoinRepository;

@Service
public class CoinListener {

    @Autowired
    CoinRepository coinRepository;

    @KafkaListener(topics = "coin", containerFactory = "kafkaListenerContainerFactory")
    public void consume(Coin coin) {
        System.out.println(coin.getName());
    }
}
