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

import com.tree.umthi.Models.Products.Product;
import com.tree.umthi.Models.User.Seller;
import com.tree.umthi.Models.User.User;
import com.tree.umthi.Service.RegistrationService;


@RestController
@RequestMapping("/register")
public class RegisterController {
    @Autowired
    private RegistrationService reg;
    
    @PostMapping("/user")
    public ResponseEntity<String> registerUser(@RequestBody User user){
        HttpHeaders headers = new HttpHeaders();
        assert( user.getEmail()!= null && user.getName()!= null && user.getPassword()!= null );
        try{
            reg.RegisterUser(user);
        }catch(Exception e){
            return new ResponseEntity<String>(e.getMessage(), HttpStatus.CONFLICT);
        }
        return new ResponseEntity<String>(HttpStatus.ACCEPTED);
    }

    @PostMapping("/seller")
    public ResponseEntity<String> registerSeller(@RequestBody Seller user,@RequestHeader HttpHeaders header){
        throw new UnsupportedOperationException();
    }

    @PostMapping("/product")
    public ResponseEntity<Product> registerProduct(@RequestBody Product details){
        throw new UnsupportedOperationException();
    }
}
