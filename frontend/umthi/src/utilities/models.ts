export interface User {
    name : String
    email : String
    password : String
}

export interface Seller extends User{
    contacts : String
    address : {
        city : String
        surbub : String
        street : String 
    }
}

export interface Admin extends User {

}

export type Plant = "Fruit" | "Vegetable" | "Herb"

export interface Product{
    name : String
    type : Plant,
    description : String | "",
    imgUrl : String | "",
    seller: Seller
}