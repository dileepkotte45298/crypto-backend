package com.protech.datamodel.user;

import java.util.ArrayList;
import java.util.List;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import com.protech.datamodel.common.CommunicationMode;
import com.protech.datamodel.common.EntityAudit;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Document(collection = "user")
public class User extends EntityAudit{
    @Id
    private String username;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private List<byte[]> profile;
    private String emailId;
    private String password;
    private Boolean enabled;
    private List<CustomRole> roles;
    private List<String> posts = new ArrayList<>();
    private List<Integer> signalsPosted = new ArrayList<>();
    private List<Integer> signalsFollowing = new ArrayList<>();
    private List<String> interests = new ArrayList<>();
    private List<String> followedUsers = new ArrayList<>();
    private List<String> followingUsers = new ArrayList<>();
    private CommunicationMode communicationMode;
}
