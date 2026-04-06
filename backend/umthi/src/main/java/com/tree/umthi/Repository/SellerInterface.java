package com.tree.umthi.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tree.umthi.Models.User.Seller;


public interface SellerInterface extends JpaRepository<Seller, Long> {
    Seller findByName(String name);

    List<Seller> findByStreet(String street);

    List<Seller> findBySuburb(String street);

    List<Seller> findByCity(String city);

}
