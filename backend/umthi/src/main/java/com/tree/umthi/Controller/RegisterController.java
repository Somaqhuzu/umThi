package com.tree.umthi.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tree.umthi.Models.User.Seller;
import com.tree.umthi.Models.User.User;
import com.tree.umthi.Service.RegistrationService;


@RestController
@RequestMapping("/register")
public class RegisterController {
    @Autowired
    private RegistrationService reg;
    
    @PostMapping("/user")
    public ResponseEntity<User> registerUser(@RequestBody User user){
        HttpHeaders header = new HttpHeaders();
        HttpStatus code;
        try{
            if(reg.RegisterUser(user)){
                code = HttpStatus.CREATED;
                return new ResponseEntity<>(code);
                /*
                    After succesful registration, the user will receive email to confirm the email address;
                */   
            }
        }
        catch(Exception e){
            code = HttpStatus.NOT_ACCEPTABLE;
            header.add("Error","USER EXIST");
            return new ResponseEntity<>(header,code);
            
        }
        code = HttpStatus.NO_CONTENT;
        return new ResponseEntity<>(code);
    }

    @PostMapping("/seller")
    public String registerSeller(@RequestBody Seller user,@RequestHeader HttpHeaders header){
        try{
            if(reg.RegisterSeller(user)){
            return "Seller: " + user.getName() + " registered succesfully";}
            return "Seller: " + user.getCity() + " could not register succesfully";
        }
        catch(Exception e){return e.getMessage();
        }
    }
}
