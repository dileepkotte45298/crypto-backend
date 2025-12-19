package com.protech.webserver.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.protech.datamodel.common.CommunicationMode;
import com.protech.datamodel.user.Signal;
import com.protech.datamodel.user.User;
import com.protech.webserver.repository.SignalRepository;
import com.protech.webserver.repository.UserRespository;
import com.protech.webserver.service.communications.AbstractCommunication;

import jakarta.annotation.PostConstruct;

@Service
public class SignalService {

    @Autowired SignalRepository signalRepository;
    @Autowired UserRespository userRespository;
    @Autowired List<AbstractCommunication> communications;
    Map<CommunicationMode, AbstractCommunication> mapOfCommunications = new HashMap<>();

    @PostConstruct
    private void init() {
        communications.forEach(s -> mapOfCommunications.put(s.getCommunicationMode(), s));
    }
    

    public void sendSignalAlerts(Signal signal){
        String userId = signal.getUsername();
        Optional<User> user = userRespository.findById(userId);
        if(user.isPresent()){
            List<User> followers = userRespository.findAllById(user.get().getFollowedUsers());
            followers.stream().forEach(follower->{
                AbstractCommunication communication = mapOfCommunications.get(follower.getCommunicationMode());
                communication.send(signal,user.get(),follower);
            });
        }
        
    }
}
