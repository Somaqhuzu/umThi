import { Outlet, useLoaderData } from "react-router-dom"
import { Product } from "../utilities/models"
import ProductCard from "../ui-components/cards"

export default function ProductPage(){
    const products = useLoaderData as unknown as Product[]
    return (
    <>
        <Outlet/>
        <div className="flex flex gap-2 sm:h-42 md:h-48 lg:h-52 overflow-x-scroll">
            {products.map((product) => (
                <ProductCard 
                    name={product.name}
                    type={product.type}
                    description={product.description}
                    imgUrl={""}
                    seller={product.seller} price={10}  />
            ))}
        </div>
    </>
        
    )
}