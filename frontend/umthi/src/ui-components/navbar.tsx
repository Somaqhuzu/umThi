export function Desktop(){
    return (
        <div className="hidden lg:block text-3xl font-bold text-blue-500">
            Desktop
        </div>
    );
}

export function Tablet(){
    return (
        <div className="hidden lg:hidden md:block text-3xl font-bold text-blue-500">
            Tablet
        </div>
    );
}

export function Mobile(){
    return (
        <div className="md:hidden text-3xl font-bold text-blue-500">
            Mobile
        </div>
    )
}

export default function NavBar(){
    return (
        <div>
            <Desktop/>
            <Tablet/>
            <Mobile/>
        </div>
    )
}