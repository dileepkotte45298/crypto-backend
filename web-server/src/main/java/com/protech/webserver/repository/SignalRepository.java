package com.protech.webserver.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.protech.datamodel.user.Signal;

public interface SignalRepository extends MongoRepository<Signal,Integer>{
    
}
