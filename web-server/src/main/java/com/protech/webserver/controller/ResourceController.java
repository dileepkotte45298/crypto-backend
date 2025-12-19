package com.protech.webserver.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.protech.datamodel.dto.CoinReqDto;
import com.protech.webserver.service.QueryAggregation;

@RestController
public class ResourceController {

    @Autowired QueryAggregation queryAggregation;

    @GetMapping("/ping")
    public ResponseEntity<String> getData(){
        return ResponseEntity.ok("Welcome to Crypto Earn");
    }

    @PostMapping("/getCoinAggr")
    @Secured({"ROLE_ADMIN"})
    public List<Document> getCoinInAggr(@RequestBody CoinReqDto coinReqDTO){
        Map<String,Object> properties = new HashMap<>();
        properties.put("coins", coinReqDTO.coins);
        properties.put("start", coinReqDTO.start);
        properties.put("finish", coinReqDTO.finish);
        return queryAggregation.runAggregationQuery("coinsByDuration", properties,"coin_daily_aggr_stats");
    }
}
