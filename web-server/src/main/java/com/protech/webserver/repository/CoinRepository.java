package com.protech.webserver.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.protech.datamodel.coin_model.Coin;

public interface CoinRepository extends MongoRepository<Coin, Integer> {

}
