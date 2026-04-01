package com.tree.umthi.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tree.umthi.Models.Products.Product;
import com.tree.umthi.Service.GetServices;

@Controller
@RestController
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

    @GetMapping("/product")
    public ResponseEntity<Product> getProductByNameAndSeller(@RequestParam("sellerId") String sellerId,@RequestParam("productName")String productName){
        System.out.println(sellerId);
        Product product = services.getProductDetails(productName, sellerId);
        return new ResponseEntity<>(product,HttpStatusCode.valueOf(200));
    }

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getProductsByDescription(){
        List<Product> products = services.getAllProducts();
        return new ResponseEntity<List<Product>>(products,HttpStatusCode.valueOf(200));
    }
}
