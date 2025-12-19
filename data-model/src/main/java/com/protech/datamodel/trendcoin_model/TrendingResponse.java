package com.protech.datamodel.trendcoin_model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class TrendingResponse {
    private String coins;

    public TrendingResponse(String coins) {
        this.coins = coins;
    }

    public TrendingResponse() {
    }

    public String getCoins() {
        return coins;
    }

    public void setCoins(String coins) {
        this.coins = coins;
    }

    @Override
    public String toString() {
        return "TrendingResponse{" +
                "coins='" + coins + '\'' +
                '}';
    }
}
