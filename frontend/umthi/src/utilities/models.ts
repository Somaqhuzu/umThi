//Stakeholder models
export interface User {
    name : String
    email : String
    password : String
}

export interface Seller extends User{
    contacts : String
    address : {
        city : String
        suburb? : String
        street? : String 
    }
}

export interface Admin extends User {

}

export type Umthi = "Fruit" | "Vegetable" | "Herb"

export interface Product{
    name : String
    type : Umthi
    description : String | ""
    imgUrl : String | ""
    price : Number,
    seller: Seller
}

type orderStatus = "Placed" | "Processing" | "Ready" | "Delivered"
export interface Order{
    buyer : User
    product : Product
    status: {date: Date,status : orderStatus}
}