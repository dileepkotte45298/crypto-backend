package com.protech.webserver.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Validate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.protech.datamodel.user.User;
import com.protech.webserver.datamodel.Follow;
import com.protech.webserver.repository.PostRepository;
import com.protech.webserver.repository.UserRespository;
import com.protech.webserver.utils.SecurityUtils;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired UserRespository userRespository;
    @Autowired PostRepository postRepository;
    
    @GetMapping("/getUser/{userId}")
    public User getUser(@PathVariable String userId){
        Validate.notNull(userId, "UserId can not be null");
        Optional<User>  user =  userRespository.findById(userId);
        return user.isPresent() ? user.get() : null;
    }

    @PostMapping("/follow")
    public ResponseEntity<String> followUser(@RequestBody Follow followDTO){
       String currentUserLogin =  SecurityUtils.getCurrentUserLogin();
       if(currentUserLogin!=null){
          if(StringUtils.equals(currentUserLogin, followDTO.currUserId)){
            Optional<User> currentUser = userRespository.findById(currentUserLogin);
            Optional<User> followUser = userRespository.findById(followDTO.followUserId);
            if(currentUser.isPresent() && followUser.isPresent()){
               currentUser.get().getFollowingUsers().add(followDTO.followUserId);
               followUser.get().getFollowedUsers().add(currentUserLogin);
               userRespository.saveAll(Arrays.asList(currentUser.get(),followUser.get()));
            }
          }
       }
       return ResponseEntity.ok("Successfully following");
    }

    @GetMapping("/recomandations/{userId}")
    public List<User> getRecommedationOfUsers(@PathVariable String userId){
        // use graph lookup to get it or user Ml models
        return null;
    }

    @PutMapping("/updateUser")
    public User updateUser(@RequestBody User user){
        return userRespository.save(user);
    }

    @DeleteMapping("/deleteUser/{userId}")
    public void deleteUser(@PathVariable String userId){
        userRespository.deleteById(userId);
    }

    @PutMapping("/deactivateUser/{userId}")
    public ResponseEntity<String> deactivateUser(@PathVariable String userId){
        Optional<User> userOptional = userRespository.findById(userId);
        if(userOptional.isPresent()){
           User user = userOptional.get();
           user.setEnabled(false);
           userRespository.save(user);
        }
        return ResponseEntity.ok("User Deactivated Successfully");
    }
}
