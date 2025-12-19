package com.protech.receiver;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.GetMapping;
import com.alibaba.fastjson.JSON;
import com.protech.datamodel.coin_model.ApiResponse;
import com.protech.datamodel.coin_model.Coin;
import com.protech.datamodel.common.GenericEvent;
import com.protech.receiver.common.RestpointEntity;

public class CoinMarketCapAppResource {

    @Autowired
    private List<DeliveryHandler> deliveryHandlers;

    @Autowired
    RestpointEntity restPointEntity;

    @Value("${crpto.coinmarketapp.api}")
    private String api_key;

    @Value("${crpto.coinmarketapp.mainURI}")
    private String main_uri;

    @GetMapping("/ping")
    public String getWelcomeMsg() {
        return "Ping Success to Receiver";
    }

    @Scheduled(fixedRateString = "${push.pollingFrequency:10000}", initialDelay = 2000)
    public void getCurrentPricePoll() {
        String uri = main_uri + "v1/cryptocurrency/listings/latest";
        List<NameValuePair> paratmers = new ArrayList<NameValuePair>();
        paratmers.add(new BasicNameValuePair("limit", "100"));
        paratmers.add(new BasicNameValuePair("convert", "INR"));
        try {
            String result = restPointEntity.makeAPICall(uri, api_key, paratmers);
            ApiResponse coinBase = JSON.parseObject(result, ApiResponse.class);
            List<Coin> coins = (List<Coin>) JSON.parseArray(coinBase.getData(), Coin.class);
            coins.forEach(coin -> {
                GenericEvent genericEvent = GenericEvent.builder()
                        .id(coin.getId())
                        .market_cap(coin.getQuote().getINR().getMarket_cap())
                        .circulating_supply(coin.getCirculating_supply())
                        .name(coin.getName())
                        .symbol(coin.getSymbol())
                        .cmc_rank(coin.getCmc_rank())
                        .price(coin.getQuote().getINR().getPrice())
                        .timestamp(coin.getTimestamp())
                        .max_supply(coin.getMax_supply())
                        .total_supply(coin.getTotal_supply())
                        .circulating_supply(coin.getCirculating_supply())
                        .build();
                deliveryHandlers.stream().forEach(handler -> {
                    handler.delivery("coin", genericEvent);
                });
            });
        } catch (IOException e) {
            System.out.println("Error: cannont access content - " + e.toString());
        } catch (URISyntaxException e) {
            System.out.println("Error: Invalid URL " + e.toString());
        }
    }

}
