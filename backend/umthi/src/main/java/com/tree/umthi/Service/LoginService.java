package com.tree.umthi.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.tree.umthi.Models.User.User;
import com.tree.umthi.Repository.UserInterface;

@Service
public class LoginService implements UserDetailsService {  
    @Autowired
    private final UserInterface user_server;

    public LoginService(UserInterface user){
        user_server = user;
    }
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        List<User> logins = user_server.findByEmail(username);
        if(logins == null)throw new UsernameNotFoundException("User with username: " + username + " not found" );
        assert(logins.size() == 1);
        UserDetails userDetails = logins.getFirst();
        return userDetails;
    }
}
