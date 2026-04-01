import axios, { AxiosResponse } from 'axios'
import { register,login } from "./http_urls";
import { User,Seller } from './models';

export function RegisterUser({name,email,password}:User):Promise<AxiosResponse>{
    console.log(name,email,password)
    const response = axios.post<User>(
        register+"/user",
        {name,email,password}
    );
    return response;
}

export function RegisterSeller({name,email,password,contacts,address}:Seller):Promise<AxiosResponse>{
    console.log(name,email,password,contacts,address)
    const response = axios.post(
        register+"/seller",
        {name,email,password,contacts,address}
    );
    return response
}

export function Login({email,password}:User):Promise<AxiosResponse>{
    const response = axios.post<User>(
        login,
        {email,password}
    );
    return response
}