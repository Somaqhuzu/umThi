package com.tree.umthi.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.tree.umthi.Models.Products.Product;
import com.tree.umthi.Models.User.Seller;
import com.tree.umthi.Models.User.User;
import com.tree.umthi.Repository.ProductInterface;
import com.tree.umthi.Repository.SellerInterface;
import com.tree.umthi.Repository.UserInterface;

@Service
public class GetServices {
    private final ProductInterface p_interface;
    private final SellerInterface s_interface;
    private final UserInterface u_interface;
    public GetServices(ProductInterface prod,SellerInterface s_interface,UserInterface u_interface){
        this.p_interface = prod;
        this.s_interface = s_interface;
        this.u_interface = u_interface;
    }
    public Product getProductDetails(String name,String seller_name){
        /*
        Retrieves specific product */
        System.out.println(name+ " " +seller_name);
        User seller = u_interface.findByName(seller_name);
        Product res = p_interface.findByNameAndSellerId(name, seller.getID());
        return res;
    }
    public List<Product> getAllProducts() {
        return p_interface.findAll();
    }
}
