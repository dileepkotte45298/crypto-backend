package com.protech.datamodel.common;

import java.io.Serializable;
import java.time.Instant;

import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public abstract class EntityAudit implements Serializable{

    @LastModifiedBy
    @JsonIgnore
    public String lastModifiedBy;

    @LastModifiedDate
    @JsonIgnore
    public long lastModifiedDate = Instant.now().toEpochMilli(); 

    @CreatedDate
    @JsonIgnore
    public long createdAt = Instant.now().toEpochMilli();

    @CreatedBy
    @JsonIgnore
    public String createdBy;
    
}
