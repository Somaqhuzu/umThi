package com.tree.umthi.Models.Products;

import java.util.List;

import com.tree.umthi.Models.User.Seller;

import io.micrometer.common.lang.Nullable;
//import io.hypersistence.utils.hibernate.type.array.StringArrayType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long product_id;

    @ManyToOne
    @JoinColumn(name = "seller_id")
    public Seller seller;
    
    public String name;

    @Column(name = "description", columnDefinition = "text[]")
    public List<String> description; //All the keywords related to the product

    
}
