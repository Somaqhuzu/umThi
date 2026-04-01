import './App.css'
import Home from './pages/home'
import { createBrowserRouter, RouterProvider } from 'react-router-dom'
import { LoadProducts, LoadProduct } from './utilities/http_get';
import ProductPage from './pages/product';

const router = createBrowserRouter([
  {
    path : "/",
    element : <Home/>,
    loader : LoadProducts,
    children : [
      {
        path : "/product/:sellerId/:productName",
        element : <ProductPage/>,
        loader : LoadProduct
      }
    ]
  },
  
])

function App() {
  return (
      <RouterProvider router={router}/>
  )
}
export default App
