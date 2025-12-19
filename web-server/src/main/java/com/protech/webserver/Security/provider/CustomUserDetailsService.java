package com.protech.webserver.security.provider;

import com.protech.datamodel.user.User;
import com.protech.webserver.repository.UserRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    UserRespository userRespository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> user = userRespository.findById(username);
        if(user.isPresent()){
            if(user.get().getEnabled()){
                UserDetails userDetails = new org.springframework.security.core.userdetails.User(user.get().getUsername(),user.get().getPassword(),user.get().getRoles());
                return  userDetails;
            }
            else{
                throw  new UsernameNotFoundException("Oh! User was deactivated");
            }
        }
        throw  new UsernameNotFoundException("Oh! Username Not Found Exception");
    }
}
