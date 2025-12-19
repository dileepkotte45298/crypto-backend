package com.protech.datamodel.coin_model;

import java.util.Date;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collation = "coins")
public class Coin {

    @Id
    private int id;
    private String name;
    private String symbol;
    private int num_market_pairs;
    private long max_supply;
    private long timestamp = new Date().getTime();

    private long circulating_supply;

    private long total_supply;

    private int cmc_rank;

    @Field("details")
    private PriceDetails quote;

    public Coin() {
    }

    public Coin(int id, String name, String symbol, int num_market_pairs, long max_supply, long circulating_supply,
            long total_supply, int cmc_rank, PriceDetails quote) {
        this.id = id;
        this.name = name;
        this.symbol = symbol;
        this.num_market_pairs = num_market_pairs;
        this.max_supply = max_supply;
        this.circulating_supply = circulating_supply;
        this.total_supply = total_supply;
        this.cmc_rank = cmc_rank;
        this.quote = quote;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public int getNum_market_pairs() {
        return num_market_pairs;
    }

    public void setNum_market_pairs(int num_market_pairs) {
        this.num_market_pairs = num_market_pairs;
    }

    public long getMax_supply() {
        return max_supply;
    }

    public void setMax_supply(long max_supply) {
        this.max_supply = max_supply;
    }

    public long getCirculating_supply() {
        return circulating_supply;
    }

    public void setCirculating_supply(long circulating_supply) {
        this.circulating_supply = circulating_supply;
    }

    public long getTotal_supply() {
        return total_supply;
    }

    public void setTotal_supply(long total_supply) {
        this.total_supply = total_supply;
    }

    public int getCmc_rank() {
        return cmc_rank;
    }

    public void setCmc_rank(int cmc_rank) {
        this.cmc_rank = cmc_rank;
    }

    public PriceDetails getQuote() {
        return quote;
    }

    public void setQuote(PriceDetails quote) {
        this.quote = quote;
    }

    @Override
    public String toString() {
        return "{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", symbol='" + symbol + '\'' +
                ", num_market_pairs=" + num_market_pairs +
                ", max_supply=" + max_supply +
                ", circulating_supply=" + circulating_supply +
                ", total_supply=" + total_supply +
                ", cmc_rank=" + cmc_rank +
                ", quote=" + quote +
                '}';
    }
}
