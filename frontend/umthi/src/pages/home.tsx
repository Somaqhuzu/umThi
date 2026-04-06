import { useState } from "react";
import { Login, RegisterSeller, RegisterUser } from "../utilities/home_page";


export default function Home(){
    // const products = useLoaderData() as Array<Product>
    // const sellers:Array<Seller> = []
    // for(let i = 0;i<products.length;i++){
    //     const seller : Seller = {
    //         name: products[i].seller.name,
    //         email: products[i].seller.email,
    //         contacts: products[i].seller.contacts,
    //         address: {
    //             city: products[i].seller.address.city,
    //             surbub: products[i].seller.address.city,
    //             street: products[i].seller.address.city,
    //         },
    //         password: "*"
    //     }
    //     sellers.push(seller)
    // }
    return (<AuthForm />)
}

function AuthForm() {
  const [signUp, setSignUp] = useState(false);
  const [buyer,setSignUpType] = useState(false);
  const [email,setEmail] = useState("")
  const [password,setPassword] = useState("")
  const [name,setName] = useState("")
  const [contacts,setContacts] = useState("")
  const [city,setCity] = useState("")
  const [suburb,setSuburb] = useState("")
  const [street,setStreet] = useState("")

  const address = {street,suburb,city}

  return (
    <div className="bg-[url('/src/assets/logo.png')] bg-center min-h-screen flex items-center justify-center bg-gray-100 p-6">
      <div className="w-full max-w-md bg-transparent shadow-lg rounded-lg p-8 space-y-6 text-black-800">
        <h2 className="text-2xl font-semibold  text-center">
          {signUp ? "Create an Account" : "Welcome Back"}
        </h2>

        {/* LOGIN FORM */}
        {!signUp && (
          <form
            onSubmit={(e) => {
              e.preventDefault();
              Login({ password, email });
            }}
            className="space-y-4 bg-transparent "
          >
            <div >
              <label className="block text-sm font-medium mb-1">
                Email
              </label>
              <input
                value={email}
                onChange={(e) => setEmail(e.target.value)}
                type="email"
                className="w-full px-4 py-2 border rounded-lg focus:ring-2 focus:ring-blue-500"
                placeholder="you@example.com"
              />
            </div>

            <div>
              <label className="block text-sm font-medium mb-1">
                Password
              </label>
              <input
                value={password}
                onChange={(e) => setPassword(e.target.value)}
                type="password"
                className="w-full px-4 py-2 border rounded-lg focus:ring-2 focus:ring-blue-500"
                placeholder="••••••••"
              />
            </div>

            <button
              type="submit"
              className="w-full bg-green-600 text-white py-2 rounded-lg hover:bg-blue-700 transition"
            >
              Log In
            </button>
          </form>
        )}

        {/* SIGNUP FORM */}
        {signUp && (
          <form className="space-y-4">
            <div>
              <label className="block text-sm font-medium mb-1">
                Full Name
              </label>
              <input
                type="text"
                value={name}
                onChange={(e)=>{setName(e.target.value)}}
                className="w-full px-4 py-2 border rounded-lg focus:ring-2 focus:ring-green-500"
                placeholder="John Doe"
              />
            </div>

            <div>
              <label className="block text-sm font-medium mb-1">
                Email
              </label>
              <input
                type="email"
                value={email}
                onChange={(e)=>{setEmail(e.target.value)}}
                className="w-full px-4 py-2 border rounded-lg focus:ring-2 focus:ring-blue-500"
                placeholder="you@example.com"
              />
            </div>

            <div>
              <label className="block text-sm font-medium mb-1">
                Password
              </label>
              <input
                type="password"
                className="w-full px-4 py-2 border rounded-lg focus:ring-2 focus:ring-blue-500"
                placeholder="••••••••"
                value={password}
                onChange={(e)=>{setPassword(e.target.value)}}
              />
            </div>
            {buyer && (
              <div>
              <legend>Address</legend>
              <label className="block text-sm font-medium mb-1">City: 
                <input 
                name="user[address][street]" className="w-full px-4 py-2 border rounded-lg focus:ring-2 focus:ring-blue-500" type="text" 
                value={name}
                onChange={(e)=>{setName(e.target.value)}}/>
              </label>
              <label className="block text-sm font-medium mb-1">Suburb:   <input name="user[address][city]" className="w-full px-4 py-2 border rounded-lg focus:ring-2 focus:ring-blue-500" type="text"/></label>
              <label className="block text-sm font-medium mb-1">Street:   <input name="user[address][city]" className="w-full px-4 py-2 border rounded-lg focus:ring-2 focus:ring-blue-500" type="text"/></label>
            </div>
            )}
            
            {buyer? <button
              type="submit"
              className="w-full bg-green-600 text-white py-2 rounded-lg hover:bg-green-700 transition"
              onSubmit={()=>
                RegisterUser({name,email,password})
              }
            >
              Sign Up
            </button>:
            <button
              type="submit"
              className="w-full bg-green-600 text-white py-2 rounded-lg hover:bg-green-700 transition"
              onSubmit={()=>{
                RegisterSeller({name,email,password,contacts,address})
              }}
            >
              Sign Up
            </button>}
            
          </form>
        )}

        {/* TOGGLE BUTTON */}
        <p className="justify-items-center text-center text-sm text-black-600">
          {signUp ? "Already have an account?" : "Don't have an account?"}{" "}
          {signUp ? 
            <>
            <button
                onClick={() => setSignUp(!signUp)}
                className="text-green-600 hover:underline font-medium"
            >
                Log in
            </button></>
            :
            <div className="flex gap-1">
              Signup as 
                <button onClick={
                  ()=>{setSignUp(!signUp); setSignUpType(true)}} 
                  className="text-green-600 hover:underline font-medium">
                  Seller
                </button>/
                <button onClick = {()=>{setSignUp(!signUp);setSignUpType(false)}} className="text-green-600 hover:underline font-medium">
                  Buyer
                </button>
            </div>
          }
          
        </p>
      </div>
    </div>
  );
}
