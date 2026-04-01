package com.tree.umthi.Models.User;

import java.util.List;

import com.tree.umthi.Models.Products.Product;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "Sellers")
public class Seller extends User{

    @Column(name = "contacts")
    String contacts;


    @Embedded
    public Address address;
    
    public Seller(Long id, String name, String email,String city,String suburb,String street) {
        super(id, name, email);
        address.city = city;
        address.suburb = suburb;
        address.street = street;
    }

    public Seller(){
        super();
    }

    public String getStreet() {
        return address.street;
    }

    public String getCity() {
        return address.city;
    }

    public String getSuburb() {
        return address.suburb;
    }

    public String getContacts() {
        return contacts;
    }

    public String getAddress() {
        if( getCity() == null || getStreet() == null || getSuburb() == null) return null;
        return getStreet() + ", " + getSuburb() + ", " + getCity();
    }

    @Override
    public String toString(){
        return super.toString() + "\n" + getAddress();
    }

    public Long getID() {
        return super.getID();
    }
}