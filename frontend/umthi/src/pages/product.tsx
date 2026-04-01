import { Outlet, useLoaderData } from "react-router-dom"
import { Product } from "../utilities/models"
import ProductCard from "../ui-components/cards"
export default function ProductPage(){
    const product_details = useLoaderData() as Product
    console.log(product_details)
    return (<>
        <div>
            <ProductCard
                name={product_details.name}
                description={product_details.description}
                seller={product_details.seller} type={"Fruit"} imgUrl={""}/>
        </div>
        <Outlet/>
    </>)
}