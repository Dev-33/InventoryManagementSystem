import React, { useState, useEffect } from 'react';
import { BrowserRouter as Router, Routes, Route, Navigate, useLocation } from 'react-router-dom';
import Login from "../src/assets/Auth/Login";
import Signup from '../src/assets/Auth/Signup';
import Handler from './Components/Main/Handler';
import Category from './Components/Category/Category';
import Navbar from './Components/nav/Navbar';
import { getToken } from './ApiController/api';
import Customer from './Components/Customers/Customer';
import ProductManage from './Components/Product/ProductManage';
import OrderManagement from './Components/Orders/OrderManagement';

function App() {
    const [isAuthenticated, setIsAuthenticated] = useState(!!getToken()); // ✅ Initialize with actual token state

    useEffect(() => {
        const token = getToken();
        setIsAuthenticated(!!token); // ✅ Update auth state dynamically
    }, []); 

    return (
        <Router>
            <MainLayout isAuthenticated={isAuthenticated}>
            <Routes>
    <Route path="/" element={isAuthenticated ? <Handler /> : <Navigate to="/login" />}>
        <Route path="categories" element={<Category />} /> {/* ✅ Category inside Handler */}
        <Route path='customers' element = {<Customer/>}/>
        <Route path='products' element = {<ProductManage/>}/>
        <Route path='orders' element= {<OrderManagement/>}/>

    </Route>
    <Route path="/login" element={<Login setIsAuthenticated={setIsAuthenticated} />} />
    <Route path="/signup" element={<Signup />} />
    <Route path="*" element={<Navigate to={isAuthenticated ? "/" : "/login"} />} />
</Routes>

            </MainLayout>
        </Router>
    );
}

// ✅ Hide Navbar on Login & Signup pages
const MainLayout = ({ children, isAuthenticated }) => {
    const location = useLocation();
    const hideNavbar = location.pathname === "/login" || location.pathname === "/signup";

    return (
        <>
            {!hideNavbar && isAuthenticated && <Navbar />}
            {children}
        </>
    );
};

export default App;
