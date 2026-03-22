package com.tree.umthi.Models.User;

import java.util.List;

import com.tree.umthi.Models.Products.Product;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Sellers")
public class Seller extends User{
    @OneToMany(mappedBy = "seller")
    public List<Product> products;

    @Column(name = "contacts")
    String contacts;

    @Embedded
    public Address address;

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
}