
import React, { useState, useEffect } from "react";
import axios from "axios";
import { useOutletContext } from "react-router-dom"; // ✅ Import context for re-renders
import { getApiBaseUrl } from "../../config";

const API_BASE_URL = `${getApiBaseUrl()}/Category_List`; // Update if needed

const Category = () => {
    const { updateTrigger, setUpdateTrigger } = useOutletContext() || {} ; // ✅ Get update state from Handler
    const [categories, setCategories] = useState([]); 
    const [categoryName, setCategoryName] = useState("");
    const [updateId, setUpdateId] = useState(null);
    const [error, setError] = useState("");
    const [loading, setLoading] = useState(true);
    const [refresh,setRefresh] = useState(false);
    useEffect(() => {
        fetchCategories();
    }, []); // ✅ Refresh table when updateTrigger changes

    const fetchCategories = async () => {
        try {
            const token = localStorage.getItem("jwtToken");
            console.log("Fetching categories..."); // ✅ Check if function is called
    
            const response = await axios.get(API_BASE_URL+"/user", {
                headers: { Authorization: `Bearer ${token}` }
            });
    
            let data = response.data;
            if (!Array.isArray(data)) {
                console.error("Invalid response format:", response.data);
                data = data.categories || [];
            }
    
            console.log("Updated Categories from Backend: ", data); // ✅ Debugging step
    
            setCategories([...data]); // ✅ Force React to re-render
        } catch (err) {
            setError("Failed to fetch categories.");
            console.error("Fetch Error:", err); // ✅ Debugging step
        } finally {
            setLoading(false);
        }
    };
    
    
    

    const handleAddCategory = async (e) => {
        e.preventDefault();
        try {
            const token = localStorage.getItem("jwtToken");
            const payload = { name: categoryName };

            const response = await axios.post(API_BASE_URL, payload, {
                headers: { Authorization: `Bearer ${token}` }
            });

            setCategories((prev) => [...prev, response.data]);
            setCategoryName("");
        } catch (err) {
            setError("Error adding category.");
        }
    };

    const handleUpdateCategory = async (e) => {
        e.preventDefault();
        try {
            const token = localStorage.getItem("jwtToken");
            const payload = { name: categoryName };
    
            const response = await axios.put(`${API_BASE_URL}/${updateId}`, payload, {
                headers: { Authorization: `Bearer ${token}` }
            });
    
            console.log("Update response:", response.data); // ✅ Debugging step
    
            setCategoryName("");
            setUpdateId(null);
    
            console.log("Fetching updated categories...");
            await fetchCategories(); // ✅ Wait for categories to update
        } catch (err) {
            setError("Error updating category.");
            console.error("Update Error:", err); // ✅ Debugging step
        }
    };
    

    const handleDeleteCategory = async (id) => {
        try {
            const token = localStorage.getItem("jwtToken");
            await axios.delete(`${API_BASE_URL}/${id}`, {
                headers: { Authorization: `Bearer ${token}` }
            });

            setCategories((prev) => prev.filter((cat) => cat.id !== id));
        } catch (err) {
            setError("Error deleting category.");
        }
    };

    return (
        <div className="max-w-4xl mx-auto p-6">
            <h2 className="text-3xl font-semibold text-gray-800 dark:text-white text-center mb-6">
                Manage Categories
            </h2>

            <form 
                onSubmit={updateId ? handleUpdateCategory : handleAddCategory} 
                className="bg-white/20 dark:bg-[#222222] backdrop-blur-md p-6 rounded-xl shadow-lg flex flex-col sm:flex-row gap-4 items-center"
            >
                <input
                    type="text"
                    placeholder="Enter category name"
                    value={categoryName}
                    onChange={(e) => setCategoryName(e.target.value)}
                    required
                    className="w-full sm:w-2/3 px-4 py-2 bg-transparent border border-gray-300 dark:border-gray-600 rounded-lg text-gray-900 dark:text-white focus:ring-2 focus:ring-blue-500 focus:outline-none"
                />
                <button 
                    type="submit" 
                    className="bg-blue-600 hover:bg-blue-700 text-white px-6 py-2 rounded-lg transition-all"
                >
                    {updateId ? "Update Category" : "Add Category"}
                </button>
            </form>

            {loading ? (
                <p className="text-center text-gray-500 dark:text-gray-400 mt-4">
                    Loading categories...
                </p>
            ) : categories.length === 0 ? (
                <p className="text-center text-gray-500 dark:text-gray-400 mt-4">
                    No categories found.
                </p>
            ) : (
                <div className="overflow-x-auto mt-6"> 
                    <table className="w-full border-collapse rounded-2xl overflow-hidden shadow-xl bg-white dark:bg-[#181818]">
                        <thead>
                            <tr className="bg-gray-200 dark:bg-[#222222] text-gray-700 dark:text-gray-300 text-lg">
                                <th className="p-4 text-left">Sr. No.</th>
                                <th className="p-4">Category Name</th>
                                <th className="p-4">Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            {categories.map((category, index) => (
                                <tr key={category.id} className="border-t border-gray-300 dark:border-gray-600 hover:bg-gray-100 dark:hover:bg-[#242424] transition-all">
                                    <td className="p-4 font-semibold text-gray-900 dark:text-white">
                                        {index + 1}
                                    </td>
                                    <td className="p-4 text-center text-gray-800 dark:text-gray-300">
                                        {category.name}
                                    </td>
                                    <td className="p-4 flex justify-center space-x-2">
                                        <button 
                                            onClick={() => {
                                                setUpdateId(category.id);
                                                setCategoryName(category.name);
                                            }} 
                                            className="bg-yellow-500 hover:bg-yellow-600 text-white px-4 py-1 rounded-md"
                                        >
                                            Update
                                        </button>
                                        <button 
                                            onClick={() => handleDeleteCategory(category.id)} 
                                            className="bg-red-600 hover:bg-red-700 text-white px-4 py-1 rounded-md"
                                        >
                                            Delete
                                        </button>
                                    </td>
                                </tr>
                            ))}
                        </tbody>
                    </table>
                </div>
            )}
        </div>
    );
};

export default Category;
