package com.protech.webserver.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.protech.datamodel.user.User;

public interface UserRespository extends MongoRepository<User, String> {

}
