package com.protech.datamodel.coin_model;

import org.springframework.data.mongodb.core.mapping.Field;

public class PriceDetails {
    @Field("inr")
    private Price INR;

    public PriceDetails(Price INR) {
        this.INR = INR;
    }

    public PriceDetails() {
    }

    public Price getINR() {
        return INR;
    }

    public void setINR(Price INR) {
        this.INR = INR;
    }
}
