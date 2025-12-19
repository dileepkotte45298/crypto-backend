package com.protech.webserver.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.protech.datamodel.user.Signal;
import com.protech.webserver.repository.SignalRepository;
import com.protech.webserver.service.SignalService;

@RestController
@RequestMapping("/signal")
public class SignalResource {
    
    @Autowired SignalRepository signalRepository;
    @Autowired SignalService signalService;

    @PostMapping("/create")
    public ResponseEntity<Signal> createSignal(@RequestBody Signal signal){
        Signal signalCreated =  signalRepository.save(signal);
        signalService.sendSignalAlerts(signalCreated);
        return ResponseEntity.ok(signalCreated);
    }

    @GetMapping("/get/{signalId}")
    public Signal getSignal(@PathVariable Integer signalId){
        Optional<Signal> signal = signalRepository.findById(signalId);
        return signal.isPresent() ? signal.get() : null;
    }

    @DeleteMapping("/delete/{signalId}")
    public void delete(@PathVariable Integer signalId){
         signalRepository.deleteById(signalId);
    }


}
