package com.protech.webserver.service.communications;

import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

import com.protech.datamodel.common.CommunicationMode;
import com.protech.datamodel.user.Signal;
import com.protech.datamodel.user.User;
import com.protech.webserver.service.QueryAggregation;

@Component
public class EmailCommunication implements AbstractCommunication{

    @Autowired JavaMailSender emailSender;
    @Autowired QueryAggregation queryAggregation;

    @Override
    public void send(Signal signal,User fromUser, User toUser) {
        
        SimpleMailMessage message = new SimpleMailMessage(); 
        message.setFrom("noreply@cryptoearn.com");
        message.setTo(toUser.getEmailId());
        message.setSubject("New Signal");
        HashMap<String,Object> properties = new HashMap<>();
        properties.put("tofirstName", toUser.getFirstName());
        properties.put("fromfirstName", fromUser.getFirstName());
        properties.put("coin", signal.getSymbol());
        properties.put("target1", signal.getTarget1());
        properties.put("target2", signal.getTarget2());
        properties.put("target3", signal.getTarget3());
        String renderTemplate = queryAggregation.getRenderedQuery("emailnewsignal", properties);
        message.setText(renderTemplate);
        emailSender.send(message);
    }

    @Override
    public CommunicationMode getCommunicationMode() {
        return CommunicationMode.email;
    }   
}
