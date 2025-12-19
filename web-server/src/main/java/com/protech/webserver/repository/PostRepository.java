package com.protech.webserver.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.protech.datamodel.user.Post;

public interface PostRepository extends MongoRepository<Post,String>  {
    
}
