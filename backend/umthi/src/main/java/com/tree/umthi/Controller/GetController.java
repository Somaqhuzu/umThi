package com.tree.umthi.Controller;

import java.util.List;

import org.apache.tomcat.util.http.parser.HttpParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jackson.autoconfigure.JacksonProperties.Json;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tree.umthi.Models.Products.Product;
import com.tree.umthi.Models.User.Address;
import com.tree.umthi.Models.User.Seller;
import com.tree.umthi.Service.GetServices;

@Controller
@RestController("/search")
@CrossOrigin
public class GetController {
    /*
    Responsible to handle all the get requests from the client
    Methods:
        1. Get Product(s)
        2. Get Seller(s)
        3. Get User 
    */
    private final GetServices services;
    
    @Autowired
    public GetController(GetServices services){
        this.services = services;
        }

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getProductsByDescription(
        @RequestParam("all")boolean all,
        @RequestParam("name")String name,
        @RequestParam("description") String[] desc,            
        @RequestParam("address")Address address){
            List<Product> products;
            if(all){
                products = services.getAllProducts();
                if(products!=null)
                    return new ResponseEntity<List<Product>>(products,HttpStatusCode.valueOf(200));
            }
            if(!name.equals("?")){
                if(!desc.equals(new String[]{})){
                    if(!(address.city.equals("") && address.suburb.equals("")&& address.street.equals(""))){

                    }
                    else{

                    }
                }
                else{

                }
            }
            else if(!desc.equals(new String[]{})){
                    if(!(address.city.equals("") && address.suburb.equals("")&& address.street.equals(""))){

                    }
                }
            else if(!(address.city.equals("") && address.suburb.equals("")&& address.street.equals(""))){
                products = services.getByAddress(address);
                new ResponseEntity<>(products,HttpStatus.OK);
            }
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        @GetMapping("/sellers")
        public ResponseEntity<List<Seller>> getSeller(@RequestParam("username") String name, @RequestParam("address") Address address){
            throw new UnsupportedOperationException();
        }
}
