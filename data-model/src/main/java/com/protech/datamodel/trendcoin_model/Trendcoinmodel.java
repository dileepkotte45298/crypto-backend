package com.protech.datamodel.trendcoin_model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Document(collation = "trending_coins")
@JsonIgnoreProperties(ignoreUnknown = true)
public class Trendcoinmodel {
    @Id
    private String id;
    private int coin_id;
    private String name;
    private String symbol;
    private int market_cap_rank;
    private String thumb;
    private String small;
    private String large;
    private String slug;

    public Trendcoinmodel(String id, int coin_id, String name, String symbol, int market_cap_rank, String thumb,
            String small, String large, String slug) {
        this.id = id;
        this.coin_id = coin_id;
        this.name = name;
        this.symbol = symbol;
        this.market_cap_rank = market_cap_rank;
        this.thumb = thumb;
        this.small = small;
        this.large = large;
        this.slug = slug;
    }

    public Trendcoinmodel() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getCoin_id() {
        return coin_id;
    }

    public void setCoin_id(int coin_id) {
        this.coin_id = coin_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public int getMarket_cap_rank() {
        return market_cap_rank;
    }

    public void setMarket_cap_rank(int market_cap_rank) {
        this.market_cap_rank = market_cap_rank;
    }

    public String getThumb() {
        return thumb;
    }

    public void setThumb(String thumb) {
        this.thumb = thumb;
    }

    public String getSmall() {
        return small;
    }

    public void setSmall(String small) {
        this.small = small;
    }

    public String getLarge() {
        return large;
    }

    public void setLarge(String large) {
        this.large = large;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    @Override
    public String toString() {
        return "Trendcoinmodel{" +
                "id='" + id + '\'' +
                ", coin_id=" + coin_id +
                ", name='" + name + '\'' +
                ", symbol='" + symbol + '\'' +
                ", market_cap_rank=" + market_cap_rank +
                ", thumb='" + thumb + '\'' +
                ", small='" + small + '\'' +
                ", large='" + large + '\'' +
                ", slug='" + slug + '\'' +
                '}';
    }
}
