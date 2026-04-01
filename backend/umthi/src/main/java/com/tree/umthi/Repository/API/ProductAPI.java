package com.tree.umthi.Repository.API;

public class ProductAPI {
    private final String product_name;
    private final String[] product_description;
    private final String seller_name;
    private final String contacts;
    private final String city;
    private final String suburb;
    private final String street;
    
    public ProductAPI(String  product_name,String[] product_description,String seller_name, String contacts,String city,String suburb,String street){
        this.product_name = product_name;
        this.product_description = product_description;
        this.seller_name = seller_name;
        this.contacts = contacts;
        this.city = city;
        this.suburb = suburb;
        this.street = street;
    }

    public String getProductName(){
        return product_name;
    }

    public String[] getProductDescription(){
        return product_description;
    }

    public String getSellerName(){
        return seller_name;
    }
    
    public String getContacts(){
        return contacts;
    }

    public String getCity(){
        return city;
    }
    public String getSuburb(){
        return suburb;
    }
    public String getStreet(){
        return this.street;
    }

    
}
