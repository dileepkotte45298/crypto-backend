package com.protech.datamodel.coin_model;

public class Price {
    private double price;
    private double market_cap;
    private float market_cap_dominance;

    public Price(double price, double market_cap, float market_cap_dominance) {
        this.price = price;
        this.market_cap = market_cap;
        this.market_cap_dominance = market_cap_dominance;
    }

    public Price() {
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getMarket_cap() {
        return market_cap;
    }

    public void setMarket_cap(double market_cap) {
        this.market_cap = market_cap;
    }

    public float getMarket_cap_dominance() {
        return market_cap_dominance;
    }

    public void setMarket_cap_dominance(float market_cap_dominance) {
        this.market_cap_dominance = market_cap_dominance;
    }
}
