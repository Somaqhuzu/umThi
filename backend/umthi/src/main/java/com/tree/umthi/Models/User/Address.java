package com.tree.umthi.Models.User;
import jakarta.persistence.Embeddable;

@Embeddable

public class Address {
    public String street; 
    public String suburb;
    public String city;
}
