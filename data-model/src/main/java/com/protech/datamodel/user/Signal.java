package com.protech.datamodel.user;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.protech.datamodel.common.EntityAudit;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Document(collation = "signals")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Signal extends EntityAudit{
    private String username;
    private String symbol;
    private String hold_price;
    private Float target1;
    private Float target2;
    private Float target3;
    private Integer target_hits;
    private Float stop_price;
    private String category;
}
