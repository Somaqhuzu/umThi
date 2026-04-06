import { Product } from "../utilities/models";
import  logo  from "../assets/logo.png"

export default function ProductCard({name="Tree of Life",description="Thou shall not consume",imgUrl=logo,seller}:Product){
  console.log(name,description)
    return (
      <>
        <div 
        className = "sm:w-40 sm:h-40 md:w-48 md:h-48 justify-items-center border-2 border-solid border-red-500 rounded-lg">
          {imgUrl}? (
          <div 
          className = "sm:w-40 sm:h-32 md:w-48 md:h-40 border-2 border-solid border-blue-200 rounded-lg p-1 bg-blue-100 flex justify-items-center">
          <img src={imgUrl as string } className="w-full"/>
          </div>)
          <div className = "sm:font-size-10 md:font-size-12 font-weight-10">
                <div className="flex flex-direction flex-wrap">
                  {name}  <p>by {}</p>
                </div>
                <p>{description}</p>
          </div>
          </div>
      </>
    );
}



