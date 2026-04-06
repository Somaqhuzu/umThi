package com.tree.umthi.Models.User;
import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Embeddable;

@Embeddable
@JsonFormat
public class Address {
    public String street; 
    public String suburb;
    public String city;
}
