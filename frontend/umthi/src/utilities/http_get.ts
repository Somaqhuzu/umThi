import { search_products,search_product } from "./http_urls"
import axios from "axios"
import { LoaderFunction } from "react-router-dom";
import { Product } from "./models";

export const LoadProduct:LoaderFunction = async ({request,params})=>{
    console.log(request)
    console.log(params)
    const response = axios.get(
        search_product,
        {
            params: params,
        }
    )
    return (await response).data
}

export const LoadProducts:LoaderFunction =  async ():Promise<Product[]>=>{
    const response = axios.get<Product[]>(
        search_products
    ) 
    return (await response).data
}
