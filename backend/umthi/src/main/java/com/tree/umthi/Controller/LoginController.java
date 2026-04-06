package com.tree.umthi.Controller;

import javax.print.DocFlavor.STRING;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tree.umthi.Models.User.User;
import com.tree.umthi.Service.LoginService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/login")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class LoginController {
    private final LoginService login;
    public LoginController(LoginService login){
        this.login = login;
    }

    @PostMapping
    public ResponseEntity<String> userLogin(HttpServletRequest request,@RequestBody User user){
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-CSRF_TOKEN",getCsrfToken(request).getToken());
        headers.set("SESSION_ID",request.getSession().getId());
        String body = "Hello";
        return new ResponseEntity<String>(body,headers,HttpStatus.OK);
    }


    private CsrfToken getCsrfToken(HttpServletRequest req){
        CsrfToken token = (CsrfToken) req.getAttribute("_csrf");
        return token;
    }
}
