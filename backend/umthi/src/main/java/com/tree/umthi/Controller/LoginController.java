package com.tree.umthi.Controller;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tree.umthi.Models.User.User;
import com.tree.umthi.Service.LoginService;

@RestController
@RequestMapping("/login")
public class LoginController {
    private final LoginService login;
    public LoginController(LoginService login){
        this.login = login;
    }

    @PostMapping
    public ResponseEntity<User> userLogin(@RequestBody User user){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        HttpHeaders header = new HttpHeaders();
        return new ResponseEntity<User>(header,HttpStatus.OK);
    }
}
