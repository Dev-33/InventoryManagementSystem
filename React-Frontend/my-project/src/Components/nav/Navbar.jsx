import React, { useState } from "react";
import { Link, useLocation } from "react-router-dom";
import "../nav/Navbar.css";
import { useNavigate } from "react-router-dom";
import { removeToken } from "../../ApiController/api";



const Navbar = () => {
  const [menuOpen, setMenuOpen] = useState(false);
  const location = useLocation();
  const isMainPage = location.pathname === "/";

  const navigate = useNavigate();

  const handleLogout = () => {
      removeToken(); // ✅ Remove JWT
      navigate("/login", { replace: true }); // ✅ Redirect to login page
      window.location.reload(); // ✅ Force re-render to update state
  };


  return (
    <>
      {/* Large Screen Navbar */}
      <nav className={`border-black border-b-2 Large-N w-full min-w-full flex justify-between items-center px-4 py-3 ${isMainPage ? "fixed" : "relative overflow-x-auto"}`}>
        {/* Logo */}
        <div className="w-[50px] h-[50px] rounded-2xl">
          <img src="/log-my.jpg" alt="Logo" className="w-full h-full rounded-2xl" />
        </div>

        {/* Menu List */}
        <ul className="flex gap-6 text-gray-700 dark:text-gray-300 font-medium big-screen">
          <Link to="/" className="nav-item"><li>Home</li></Link>
          <Link to="/categories" className="nav-item"><li>Category</li></Link>
          <Link to="/products" className="nav-item"><li>Product</li></Link>
          <Link to="/customers" className="nav-item"><li>Customer</li></Link>
          <Link to="/orders" className="nav-item"><li>Order</li></Link>
          <Link to="/view-order" className="nav-item"><li>View Order</li></Link>
          <li onClick={handleLogout}>LogOut</li>
        </ul>

        {/* Mobile Menu Icon */}
        <div className="md:hidden cursor-pointer" onClick={() => setMenuOpen(!menuOpen)}>
          <img src={menuOpen ? "/close.png" : "/menu.png"} alt="Menu" className="w-8 h-8" />
        </div>
      </nav>

      {/* Mobile Menu */}
      {menuOpen && (
        <nav className="Small-N w-full min-w-full absolute top-16 left-0 bg-white  shadow-lg overflow-x-auto">
          <ul className="flex flex-row text-center py-4 space-x-4">
            <Link to="/" className="nav-item" onClick={() => setMenuOpen(false)}><li>Home</li></Link>
            <Link to="/categories" className="nav-item" onClick={() => setMenuOpen(false)}><li>Category</li></Link>
            <Link to="/products" className="nav-item" onClick={() => setMenuOpen(false)}><li>Product</li></Link>
            <Link to="/customers" className="nav-item" onClick={() => setMenuOpen(false)}><li>Customer</li></Link>
            <Link to="/orders" className="nav-item" onClick={() => setMenuOpen(false)}><li>Order</li></Link>
            <Link to="/view-order" className="nav-item" onClick={() => setMenuOpen(false)}><li>View Order</li></Link>
            <Link to="/logout" className="nav-item" onClick={() => setMenuOpen(false)}><li>LogOut</li></Link>
          </ul>
        </nav>
      )}
    </>
  );
};

export default Navbar;
