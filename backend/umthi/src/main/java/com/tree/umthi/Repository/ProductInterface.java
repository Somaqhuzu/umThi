package com.tree.umthi.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.tree.umthi.Models.Products.Product;
public interface ProductInterface extends JpaRepository<Product, Long> {
    public Product findByName(String name);

    @Query(value="SELECT * FROM Products WHERE description @> ARRAY[:desc]",nativeQuery = true)
    public List<Product> findByDescription(@Param("desc") String keyword);

    @Query(value = "SELECT * FROM Products WHERE description @> cast(:keywords as text[])", nativeQuery = true)
    public List<Product> findByDescriptions(@Param("keywords") String[] keywords);

    @Query(value="SELECT * FROM PRODUCTS WHERE name = :product_name AND seller_id = :user_id",nativeQuery = true)
    public Product findByNameAndSellerId(@Param("product_name")String name, @Param("user_id")Long id);

    @Query(value = "SELECT * FROM PRODUCTS WHERE seller_id = :id",nativeQuery = true)
    public List<Product> findBySeller(Long id);

}
