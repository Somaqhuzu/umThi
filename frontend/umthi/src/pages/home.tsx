import { NavLink, Outlet, useLoaderData, useParams } from "react-router-dom";
import ProductCard from "../ui-components/cards";
import { Product, Seller, User } from "../utilities/models";


export default function Home(){

    const products = useLoaderData() as Array<Product>
    const sellers:Array<Seller> = []
    console.log(products)
    for(let i = 0;i<products.length;i++){
        console.log(products[i])
        const seller : Seller = {
            name: products[i].seller.name,
            email: products[i].seller.email,
            contacts: products[i].seller.contacts,
            address: {
                city: products[i].seller.address.city,
                surbub: products[i].seller.address.city,
                street: products[i].seller.address.city,
            },
            password: "*"
        }
        sellers.push(seller)
    }

    return(
        <div className="justify-items-center items-center bg-red-100 grid grid-cols-1 sm:grid-cols-2 md:grid-cols-3 lg:grid-cols-3 gap-6 p-4">
            {Array.from({ length: products.length }, (_, index) => (
                <NavLink to={"/product/" + sellers[index].name +"/"+ products[index].name}>
                    <ProductCard
                    name={products[index].name}
                    description={products[index].description} type={"Fruit"} imgUrl={""} seller={sellers[index]}/>
                </NavLink>
                
            ))}
        </div>
    )
}