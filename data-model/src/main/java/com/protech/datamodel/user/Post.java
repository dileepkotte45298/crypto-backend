package com.protech.datamodel.user;

import java.util.List;
import java.util.Map;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.protech.datamodel.common.EntityAudit;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Document("posts")
public class Post extends EntityAudit{
    @Id
    private String postId;
    private String userId;
    private List<List<byte[]>> imagesBytes;
    private String content;
    private Integer likes;
    private Map<String,String> comments;
    private Integer impressions;
    private List<String> keywords;
}
