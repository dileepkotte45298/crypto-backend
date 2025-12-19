package com.protech.receiver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.admin.SpringApplicationAdminJmxAutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootApplication
@EnableScheduling
@EnableAutoConfiguration(exclude = {
		SpringApplicationAdminJmxAutoConfiguration.class })
@EnableAsync
public class ReceiverApplication {

	private static final Logger log = LoggerFactory.getLogger(ReceiverApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(ReceiverApplication.class, args);
	}

	@Bean
	@ConditionalOnProperty("push.connectors.coinmarketcap")
	CoinMarketCapAppResource coinMarketCapAppResource() {
		log.info("Coin Market Cap is Enabled");
		return new CoinMarketCapAppResource();
	}

}
