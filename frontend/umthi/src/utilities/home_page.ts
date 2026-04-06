import axios, { AxiosHeaders, AxiosResponse, AxiosResponseHeaders } from 'axios'
import { register,login } from "./http_urls";
import { User,Seller } from './models';
import { useNavigate } from 'react-router-dom';

export const RegisterUser = async ({name,email,password}:User):Promise<AxiosResponse>=>{
    console.log(name,email,password)
    const response = axios.post<User>(
        register+"/user",
        {name,email,password}
    );
    return response;
}

export const RegisterSeller = async ({name,email,password,contacts,address}:Seller)=>{
    console.log(name,email,password,contacts,address)
    const response:AxiosResponse = await axios.post(
        register+"/seller",
        {name,email,password,contacts,address}
    );
    if(response.status == 200)
    {
        const nav = useNavigate()
    }
}

interface loginDet {
    email: string
    password: string
}
export const Login = async ({email, password}: loginDet): Promise<AxiosResponse<User>> => {
    const response = await axios.post<User>(
        login,
        {email, password}
    )
    return response
}