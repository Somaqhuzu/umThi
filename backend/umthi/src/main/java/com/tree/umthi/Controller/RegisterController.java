package com.tree.umthi.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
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
    public String registerUser(@RequestBody User user,@RequestHeader HttpHeaders header){
        try{
            if(reg.RegisterUser(user)){
            return "User: " + user.getName() + " registered succesfully";}
            return "User: " + user.getName() + " could not register succesfully";
        }
        catch(Exception e){return e.getMessage();
        }
    }

    @PostMapping("/seller")
    public String registerSeller(@RequestBody Seller user,@RequestHeader HttpHeaders header){
        System.out.println(user.getContacts());
        try{
            if(reg.RegisterSeller(user)){
            return "Seller: " + user.getName() + " registered succesfully";}
            return "Seller: " + user.getCity() + " could not register succesfully";
        }
        catch(Exception e){return e.getMessage();
        }
    }
}
