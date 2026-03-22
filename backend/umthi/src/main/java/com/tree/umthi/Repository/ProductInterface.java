package com.tree.umthi.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.tree.umthi.Models.Products.Product;

public interface ProductInterface extends JpaRepository<Product, Long> {
    public List<Product> findByName(String name);

    @Query(value="SELECT * FROM Products WHERE description @> ARRAY[:desc]",nativeQuery = true)
    public List<Product> findByDescription(@Param("desc") String keyword);

    @Query(value = "SELECT * FROM Products WHERE description @> cast(:keywords as text[])", nativeQuery = true)
    public List<Product> findByDescriptions(@Param("keywords") List<String> keywords);
}
