package com.tree.umthi.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.tree.umthi.Models.Products.Product;
import com.tree.umthi.Repository.API.ProductAPI;

public interface ProductInterface extends JpaRepository<Product, Long> {
    public Product findByName(String name);

    @Query(value="SELECT * FROM Products WHERE description @> ARRAY[:desc]",nativeQuery = true)
    public List<Product> findByDescription(@Param("desc") String keyword);

    @Query(value = "SELECT * FROM Products WHERE description @> cast(:keywords as text[])", nativeQuery = true)
    public List<Product> findByDescriptions(@Param("keywords") List<String> keywords);

    @Query(value="SELECT * FROM PRODUCTS WHERE name = :product_name AND seller_id = :user_id",nativeQuery = true)
    public Product findByNameAndSellerId(@Param("product_name")String name, @Param("user_id")Long id);

}
/*

    Product:
        id : Long
        name : String
        description : String[]
        seller: {    
            id : Long
            email : String
            password : BCrpytEncoded String
            name : String
            address : {
                ...
            }
        }
    Query: "
        (select product_id,product_name,description,seller_id,name as seller_name,email,contacts,city,suburb from (SELECT * FROM (SELECT u.id,u.email,u.name,s.contacts,s.city,s.suburb,s.street from users u inner join sellers s on u.id = s.id) seller inner join (SELECT p.product_id,p.description,p.seller_id,p.name as product_name FROM products p where p.name='Apple') product on product.seller_id = seller.id)); 
    "

*/