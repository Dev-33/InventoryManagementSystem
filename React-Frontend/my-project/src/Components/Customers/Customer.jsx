
import React, { useState, useEffect } from "react";
import axios from "axios";
import { useOutletContext } from "react-router-dom";
import { getApiBaseUrl } from "../../config";

const API_BASE_URL = `${getApiBaseUrl()}/Customer_List`;

const Customer = () => {
    const { updateTrigger, setUpdateTrigger } = useOutletContext() || {};
    const [customers, setCustomers] = useState([]);
    const [customerName, setCustomerName] = useState("");
    const [customerEmail, setCustomerEmail] = useState("");
    const [customerContact, setCustomerContact] = useState("");
    const [updateId, setUpdateId] = useState(null);
    const [error, setError] = useState("");
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        fetchCustomers();
    }, []);

    const fetchCustomers = async () => {
        try {
            const token = localStorage.getItem("jwtToken");
            const response = await axios.get(API_BASE_URL + "/user", {
                headers: { Authorization: `Bearer ${token}` }
            });

            setCustomers(response.data);
        } catch (err) {
            setError("Failed to fetch customers.");
            console.error("Fetch Error:", err);
        } finally {
            setLoading(false);
        }
    };

    const handleAddCustomer = async (e) => {
        e.preventDefault();
        try {
            const token = localStorage.getItem("jwtToken");
            const payload = { name: customerName, email: customerEmail, contact_number: customerContact };

            const response = await axios.post(API_BASE_URL, payload, {
                headers: { Authorization: `Bearer ${token}` }
            });

            setCustomers([...customers, response.data]);
            setCustomerName("");
            setCustomerEmail("");
            setCustomerContact("");
        } catch (err) {
            setError("Error adding customer.");
        }
    };

    const handleUpdateCustomer = async (e) => {
        e.preventDefault();
        try {
            const token = localStorage.getItem("jwtToken");
            const payload = { name: customerName, email: customerEmail, contact_number: customerContact };

            await axios.put(`${API_BASE_URL}/${updateId}`, payload, {
                headers: { Authorization: `Bearer ${token}` }
            });

            fetchCustomers();
            setCustomerName("");
            setCustomerEmail("");
            setCustomerContact("");
            setUpdateId(null);
        } catch (err) {
            setError("Error updating customer.");
        }
    };

    const handleDeleteCustomer = async (id) => {
        try {
            const token = localStorage.getItem("jwtToken");
            await axios.delete(`${API_BASE_URL}/${id}`, {
                headers: { Authorization: `Bearer ${token}` }
            });
            setCustomers(customers.filter((customer) => customer.id !== id));
        } catch (err) {
            setError("Error deleting customer.");
        }
    };

    return (
        <div className="max-w-3xl mx-auto p-6 rounded-2xl bg-[#2C2C2E] shadow-xl">
            <h2 className="text-3xl font-semibold text-white text-center mb-6">Manage Customers</h2>

            <form onSubmit={updateId ? handleUpdateCustomer : handleAddCustomer} className="bg-[#3A3A3C] p-6 rounded-xl shadow-md flex flex-col gap-4">
                <input type="text" placeholder="Enter customer name" value={customerName} onChange={(e) => setCustomerName(e.target.value)} required className="px-4 py-2 bg-[#505052] text-white border-none rounded-lg focus:ring-2 focus:ring-blue-500" />
                <input type="email" placeholder="Enter email" value={customerEmail} onChange={(e) => setCustomerEmail(e.target.value)} required className="px-4 py-2 bg-[#505052] text-white border-none rounded-lg focus:ring-2 focus:ring-blue-500" />
                <input type="text" placeholder="Enter contact number" value={customerContact} onChange={(e) => setCustomerContact(e.target.value)} required className="px-4 py-2 bg-[#505052] text-white border-none rounded-lg focus:ring-2 focus:ring-blue-500" />
                <button type="submit" className="bg-blue-600 hover:bg-blue-700 text-white px-6 py-2 rounded-lg transition-all">{updateId ? "Update Customer" : "Add Customer"}</button>
            </form>

            {loading ? (
                <p className="text-center text-gray-400 mt-4">Loading customers...</p>
            ) : customers.length === 0 ? (
                <p className="text-center text-gray-400 mt-4">No customers found.</p>
            ) : (
                <table className="w-full border-collapse mt-6 rounded-2xl overflow-hidden bg-[#3A3A3C] shadow-lg">
                    <thead>
                        <tr className="bg-[#48484A] text-white text-lg">
                            <th className="p-4 text-left">#</th>
                            <th className="p-4">Name</th>
                            <th className="p-4">Email</th>
                            <th className="p-4">Contact</th>
                            <th className="p-4">Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        {customers.map((customer, index) => (
                            <tr key={customer.id} className="border-t border-gray-600 hover:bg-[#48484A] transition-all">
                                <td className="p-4 text-white">{index + 1}</td>
                                <td className="p-4 text-center text-white">{customer.name}</td>
                                <td className="p-4 text-center text-white">{customer.email}</td>
                                <td className="p-4 text-center text-white">{customer.contact_number}</td>
                                <td className="p-4 flex justify-center space-x-2">
                                    <button onClick={() => {
                                        setUpdateId(customer.id);
                                        setCustomerName(customer.name);
                                        setCustomerEmail(customer.email);
                                        setCustomerContact(customer.contact_number);
                                    }} className="bg-yellow-500 hover:bg-yellow-600 text-white px-4 py-1 rounded-md">Update</button>
                                    <button onClick={() => handleDeleteCustomer(customer.id)} className="bg-red-600 hover:bg-red-700 text-white px-4 py-1 rounded-md">Delete</button>
                                </td>
                            </tr>
                        ))}
                    </tbody>
                </table>
            )}
        </div>
    );
};

export default Customer;

