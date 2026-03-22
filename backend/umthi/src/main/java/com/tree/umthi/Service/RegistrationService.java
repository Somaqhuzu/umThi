package com.tree.umthi.Service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.tree.umthi.Models.User.Seller;
import com.tree.umthi.Models.User.User;
import com.tree.umthi.Repository.SellerInterface;
import com.tree.umthi.Repository.UserInterface;

@Service
public class RegistrationService {
    private final UserInterface user;
    private final SellerInterface seller;
    private final BCryptPasswordEncoder encoder;
    
    public RegistrationService(UserInterface user, SellerInterface seller, BCryptPasswordEncoder encoder){
        this.user = user;
        this.seller = seller;
        this.encoder = encoder;
    }

    public boolean RegisterUser(User user) throws Exception{
        if(this.user.findByEmail(user.getEmail()).size() > 0)throw new Exception("Email already exists on the system");
        try{
            String encodedPassword = encoder.encode(user.getPassword());
            user.setPassword(encodedPassword);
            this.user.save(user);
            return true;
        }
        catch(Exception e){
            return false;
        }
    }

    public boolean RegisterSeller(Seller user) throws Exception{
        if(this.user.findByEmail(user.getEmail()).size() > 0)throw new Exception("Email already exists on the system");
        System.out.println(user);
        if(user.getStreet() == null || user.getSuburb() == null || user.getCity() == null)throw new Exception("Seller must have a complete address");
        try{
            String encodedPassword = encoder.encode(user.getPassword());
            user.setPassword(encodedPassword);
            this.seller.save(user);
            return true;
        }
        catch(Exception e){
            return false;
        }
    }

}
