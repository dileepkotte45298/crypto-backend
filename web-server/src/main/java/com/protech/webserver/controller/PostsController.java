package com.protech.webserver.controller;

import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.protech.datamodel.user.Post;
import com.protech.datamodel.user.User;
import com.protech.webserver.repository.PostRepository;
import com.protech.webserver.repository.UserRespository;
import com.protech.webserver.utils.SecurityUtils;

@RestController
@RequestMapping("/posts")
public class PostsController {

     @Autowired PostRepository postRepository;
     @Autowired UserRespository userRespository;


    @PostMapping("/post")
    public ResponseEntity<String> contentPost(@RequestBody Post post){
        String userId = post.getUserId();
        String currentUserLogin =  SecurityUtils.getCurrentUserLogin();
        if(currentUserLogin!=null){
          if(StringUtils.equals(currentUserLogin, userId)){
            Post updatepost =  postRepository.save(post);
            Optional<User> currentUser = userRespository.findById(currentUserLogin);
            if(currentUser.isPresent()){
                currentUser.get().getPosts().add(updatepost.getPostId());
                userRespository.save(currentUser.get());
                return ResponseEntity.ok("posted successfully");
            }
          }
        }
        return ResponseEntity.badRequest().body("Unsuccessful");
    }


}
