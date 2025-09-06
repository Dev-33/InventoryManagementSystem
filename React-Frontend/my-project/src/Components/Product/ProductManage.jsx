


import React, { useState, useEffect } from "react";
import axios from "axios";
import { useOutletContext } from "react-router-dom";
import { getApiBaseUrl } from "../../config";
const API_BASE_URL = `${getApiBaseUrl()}/PM_List`;
const CATEGORY_API_URL = `${getApiBaseUrl()}/Category_List/user`;

const ProductManage = () => {
    const { updateTrigger, setUpdateTrigger } = useOutletContext() || {};
    const [products, setProducts] = useState([]);
    const [categories, setCategories] = useState([]);
    const [searchTerm, setSearchTerm] = useState("");
    const [filteredCategories, setFilteredCategories] = useState([]);
    const [selectedCategory, setSelectedCategory] = useState(null);
    const [productName, setProductName] = useState("");
    const [quantity, setQuantity] = useState("");
    const [price, setPrice] = useState("");
    const [description, setDescription] = useState("");
    const [updateId, setUpdateId] = useState(null);
    const [errorMessage, setErrorMessage] = useState("");
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        fetchProducts();
        fetchCategories();
    }, []);

    const fetchProducts = async () => {
        try {
            const token = localStorage.getItem("jwtToken");
            const response = await axios.get(`${API_BASE_URL}/user`, {
                headers: { Authorization: `Bearer ${token}` }
            });
            setProducts(response.data);
        } catch (err) {
            setErrorMessage("Failed to fetch products.");
        } finally {
            setLoading(false);
        }
    };

    const fetchCategories = async () => {
        try {
            const token = localStorage.getItem("jwtToken");
            const response = await axios.get(CATEGORY_API_URL, {
                headers: { Authorization: `Bearer ${token}` }
            });
            setCategories(response.data);
        } catch (err) {
            setErrorMessage("Failed to fetch categories.");
        }
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            const token = localStorage.getItem("jwtToken");
            const payload = {
                name: productName,
                quantity: parseInt(quantity),
                price: parseFloat(price),
                description,
                category_id: selectedCategory?.id || "",
                category_name: selectedCategory?.name || ""
            };
            
            if (updateId) {
                await axios.put(`${API_BASE_URL}/${updateId}`, payload, {
                    headers: { Authorization: `Bearer ${token}` }
                });
            } else {
                await axios.post(API_BASE_URL, payload, {
                    headers: { Authorization: `Bearer ${token}` }
                });
            }
            
            fetchProducts();
            resetForm();
        } catch (err) {
            setErrorMessage("Error saving product.");
        }
    };

    const handleUpdate = (product) => {
        setUpdateId(product.id);
        setProductName(product.name);
        setQuantity(product.quantity);
        setPrice(product.price);
        setDescription(product.description);
        setSelectedCategory({ id: product.category_id, name: product.category_name });
    };

    const handleDelete = async (id) => {
        try {
            const token = localStorage.getItem("jwtToken");
            await axios.delete(`${API_BASE_URL}/${id}`, {
                headers: { Authorization: `Bearer ${token}` }
            });
            fetchProducts();
        } catch (err) {
            setErrorMessage("Error deleting product.");
        }
    };

    const resetForm = () => {
        setProductName("");
        setQuantity("");
        setPrice("");
        setDescription("");
        setSearchTerm("");
        setSelectedCategory(null);
        setUpdateId(null);
    };

    const handleSearchChange = (e) => {
        const value = e.target.value;
        setSearchTerm(value);
        if (value.trim() === "") {
            setFilteredCategories([]);
        } else {
            setFilteredCategories(categories.filter(cat => cat.name.toLowerCase().includes(value.toLowerCase())));
        }
    };

    const handleCategorySelect = (category) => {
        setSelectedCategory(category);
        setSearchTerm(category.name);
        setFilteredCategories([]);
    };

    return (
        <div className="max-w-3xl mx-auto p-6 rounded-2xl bg-[#2C2C2E] shadow-xl text-white">
            <h2 className="text-3xl font-semibold text-center mb-6">Manage Products</h2>
            {errorMessage && <p className="text-red-500 text-center mb-4">{errorMessage}</p>}
            
            <form onSubmit={handleSubmit} className="bg-[#3A3A3C] p-6 rounded-xl shadow-md flex flex-col gap-4">
                <input type="text" placeholder="Product Name" value={productName} onChange={(e) => setProductName(e.target.value)} required className="px-4 py-2 bg-[#505052] text-white border-none rounded-lg focus:ring-2 focus:ring-blue-500" />
                
                {/* Category Search Bar */}
                <div className="relative">
                    <input 
                        type="text" 
                        placeholder="Search Category..." 
                        value={searchTerm} 
                        onChange={handleSearchChange}
                        className="px-4 py-2 bg-[#505052] text-white border-none rounded-lg focus:ring-2 focus:ring-blue-500 w-full"
                    />
                    {filteredCategories.length > 0 && (
                        <ul className="absolute z-10 bg-[#3A3A3C] rounded-lg mt-1 w-full border border-gray-600 shadow-lg">
                            {filteredCategories.map((category) => (
                                <li key={category.id} 
                                    className="p-2 hover:bg-[#48484A] cursor-pointer"
                                    onClick={() => handleCategorySelect(category)}
                                >
                                    {category.name}
                                </li>
                            ))}
                        </ul>
                    )}
                </div>

                <input type="number" placeholder="Quantity" value={quantity} onChange={(e) => setQuantity(e.target.value)} required className="px-4 py-2 bg-[#505052] text-white border-none rounded-lg focus:ring-2 focus:ring-blue-500" />
                <input type="number" placeholder="Price" value={price} onChange={(e) => setPrice(e.target.value)} required className="px-4 py-2 bg-[#505052] text-white border-none rounded-lg focus:ring-2 focus:ring-blue-500" />
                <textarea placeholder="Description" value={description} onChange={(e) => setDescription(e.target.value)} required className="px-4 py-2 bg-[#505052] text-white border-none rounded-lg focus:ring-2 focus:ring-blue-500" />
                <button type="submit" className="bg-blue-600 hover:bg-blue-700 text-white px-6 py-2 rounded-lg transition-all">{updateId ? "Update Product" : "Add Product"}</button>
            </form>

            {/* Product Table */}
            <table className="w-full border-collapse rounded-2xl overflow-hidden shadow-xl bg-[#3A3A3C] mt-6">
                <thead>
                    <tr className="bg-[#48484A] text-white text-lg">
                        <th className="p-4 text-left">#</th>
                        <th className="p-4">Name</th>
                        <th className="p-4">Quantity</th>
                        <th className="p-4">Price</th>
                        <th className="p-4">Category</th>
                        <th className="p-4">Actions</th>
                    </tr>
                </thead>
                <tbody>
                    {products.map((product, index) => (
                        <tr key={product.id} className="border-t border-gray-600 hover:bg-[#48484A] transition-all">
                            <td className="p-4 text-white">{index + 1}</td>
                            <td className="p-4 text-center text-white">{product.name}</td>
                            <td className="p-4 text-center text-white">{product.quantity}</td>
                            <td className="p-4 text-center text-white">${product.price}</td>
                            <td className="p-4 text-center text-white">{product.category_name}</td>
                            <td className="p-4 flex justify-center space-x-2">
                                <button onClick={() => handleUpdate(product)} className="bg-yellow-500 hover:bg-yellow-600 text-white px-4 py-1 rounded-md">Update</button>
                                <button onClick={() => handleDelete(product.id)} className="bg-red-600 hover:bg-red-700 text-white px-4 py-1 rounded-md">Delete</button>
                            </td>
                        </tr>
                    ))}
                </tbody>
            </table>
        </div>
    );
};

export default ProductManage;
