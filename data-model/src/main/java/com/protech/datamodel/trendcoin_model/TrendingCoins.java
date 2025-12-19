package com.protech.datamodel.trendcoin_model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class TrendingCoins {

    private String item;

    public TrendingCoins(String item) {
        this.item = item;
    }

    public TrendingCoins() {
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    @Override
    public String toString() {
        return "TrendingCoins{" +
                "item='" + item + '\'' +
                '}';
    }
}
