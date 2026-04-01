package com.tree.umthi.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tree.umthi.Models.User.Seller;


public interface SellerInterface extends JpaRepository<Seller, Long> {
    Seller findByName(String name);
}
