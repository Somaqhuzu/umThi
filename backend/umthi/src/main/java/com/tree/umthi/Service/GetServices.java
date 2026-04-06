package com.tree.umthi.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.tree.umthi.Models.Products.Product;
import com.tree.umthi.Models.User.Address;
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

    public List<Product> getProductByDescription(String[] desc){
        List<Product> products = p_interface.findByDescriptions(desc);

        return products;
    }

    public List<Product> getByAddress(Address address){
        /*
        1. Get all the sellers who use the address
        2. Get all the products sold by the sellers */ 
        List<Seller> sellers = null;
        if(address.street!=null || address.street!="")
            sellers = s_interface.findByStreet(address.street);
        else if(address.suburb!=null || address.suburb!="")
            sellers = s_interface.findBySuburb(address.suburb);
        else if (address.city!=null || address.city!="");
            sellers = s_interface.findByCity(address.city);
        if(sellers != null){
            List<Product> products = new ArrayList<>();
            for(Seller seller:sellers){
                products.addAll(p_interface.findBySeller(seller.getID()));
            }
            if(products.size()>0)
                return products;
        }
        return null;
    }
}
