
 
import React, { useState, useEffect } from "react";
import axios from "axios";
import { getApiBaseUrl } from "../../config";
const API_BASE_URL = `${getApiBaseUrl()}`;
const ORDER_API_URL = `${API_BASE_URL}/orders`;
const CUSTOMER_API_URL = `${API_BASE_URL}/Customer_List/user`;
const PRODUCT_API_URL = `${API_BASE_URL}/PM_List/user`;
const PDF_API_URL = `${API_BASE_URL}/orders/generate-pdf`;

const OrderManagement = () => {
  const [orders, setOrders] = useState([]);
  const [customers, setCustomers] = useState([]);
  const [products, setProducts] = useState([]);
  const [selectedCustomer, setSelectedCustomer] = useState(null);
  const [selectedProduct, setSelectedProduct] = useState(null);
  const [quantity, setQuantity] = useState("");
  const [errorMessage, setErrorMessage] = useState("");
  const [updateMode, setUpdateMode] = useState(false);
  const [updateId, setUpdateId] = useState(null);

  useEffect(() => {
    const token = localStorage.getItem("jwtToken");
    if (!token) {
      setErrorMessage("No token found. Please log in.");
      return;
    }

    fetchOrders();
    fetchCustomers();
    fetchProducts();
  }, []);

  // Fetch all orders
  const fetchOrders = async () => {
    try {
      const token = localStorage.getItem("jwtToken");
      const response = await axios.get(`${ORDER_API_URL}/user`, {
        headers: { Authorization: `Bearer ${token}` },
      });
      console.log("Orders Response:", response.data); // Debugging
      setOrders(response.data);

      // Set the first order's customer as the default for subsequent orders
      if (response.data.length > 0) {
        const firstOrder = response.data[0];
        setSelectedCustomer({
          id: firstOrder.customerId,
          name: firstOrder.customerName,
        });
      }
    } catch (err) {
      setErrorMessage("Failed to fetch orders.");
      console.error("Error fetching orders:", err);
    }
  };

  // Fetch all customers
  const fetchCustomers = async () => {
    try {
      const token = localStorage.getItem("jwtToken");
      const response = await axios.get(CUSTOMER_API_URL, {
        headers: { Authorization: `Bearer ${token}` },
      });
      setCustomers(response.data);
    } catch (err) {
      setErrorMessage("Failed to fetch customers.");
      console.error("Error fetching customers:", err);
    }
  };

  // Fetch all products
  const fetchProducts = async () => {
    try {
      const token = localStorage.getItem("jwtToken");
      const response = await axios.get(PRODUCT_API_URL, {
        headers: { Authorization: `Bearer ${token}` },
      });
      setProducts(response.data);
    } catch (err) {
      setErrorMessage("Failed to fetch products.");
      console.error("Error fetching products:", err);
    }
  };

  // Handle form submission for creating/updating an order
  const handleCreateOrUpdateOrder = async (e) => {
    e.preventDefault();

    if (!selectedCustomer || !selectedProduct || !quantity) {
      setErrorMessage("Please fill in all fields.");
      return;
    }

    const token = localStorage.getItem("jwtToken");
    if (!token) {
      setErrorMessage("No token found. Please log in.");
      return;
    }

    try {
      const payload = {
        customerId: selectedCustomer.id, // Ensure customerId is always included
        productId: selectedProduct.id,
        quantity: parseInt(quantity),
      };

      console.log("Payload:", payload); // Debugging

      const response = await axios.post(
        `${ORDER_API_URL}/create`,
        payload,
        {
          headers: { Authorization: `Bearer ${token}` },
        }
      );

      console.log("Order created:", response.data); // Debugging
      setQuantity("");
      setSelectedProduct(null);
      setUpdateMode(false);
      setUpdateId(null);
      fetchOrders();
    } catch (err) {
      // Display backend error message
      setErrorMessage(err.response?.data || "Error creating/updating the order.");
      console.error("Error:", err.response ? err.response.data : err.message); // Debugging
    }
  };

  // Handle order deletion
  const handleDeleteOrder = async (orderId) => {
    try {
      const token = localStorage.getItem("jwtToken");
      await axios.delete(`${ORDER_API_URL}/delete/${orderId}`, {
        headers: { Authorization: `Bearer ${token}` },
      });
      fetchOrders();
    } catch (err) {
      setErrorMessage("Error deleting the order.");
      console.error("Error:", err);
    }
  };

  // Handle order update (populate form with existing order data)
  const handleUpdateOrder = (order) => {
    setSelectedProduct(products.find((p) => p.id === order.productId));
    setQuantity(order.quantity);
    setUpdateMode(true);
    setUpdateId(order.id);
  };

  // Handle PDF generation
  const handleGeneratePDF = async () => {
    try {
      const token = localStorage.getItem("jwtToken");
      const response = await axios.get(PDF_API_URL, {
        headers: { Authorization: `Bearer ${token}` },
        responseType: "blob",
      });

      const url = window.URL.createObjectURL(new Blob([response.data]));
      const link = document.createElement("a");
      link.href = url;
      link.setAttribute("download", "orders.pdf");
      document.body.appendChild(link);
      link.click();
      document.body.removeChild(link);
    } catch (err) {
      setErrorMessage("Error generating PDF.");
      console.error("Error:", err);
    }
  };

  // Handle clearing all orders
  const handleClearOrders = async () => {
    try {
      const token = localStorage.getItem("jwtToken");
      await axios.delete(`${ORDER_API_URL}/deleteAll`, {
        headers: { Authorization: `Bearer ${token}` },
      });
      fetchOrders();
    } catch (err) {
      setErrorMessage("Error clearing orders.");
      console.error("Error:", err);
    }
  };

  return (
    <div className="max-w-4xl mx-auto p-6 bg-gray-100 rounded-lg shadow-lg">
      <h1 className="text-2xl font-bold mb-6 text-center">Order Management</h1>

      {errorMessage && <p className="text-red-500 text-center mb-4">{errorMessage}</p>}

      <form onSubmit={handleCreateOrUpdateOrder} className="bg-white p-6 rounded-lg shadow-md mb-6">
        <h2 className="text-xl font-semibold mb-4">{updateMode ? "Update Order" : "Create Order"}</h2>

        {/* Customer Dropdown */}
        <div className="mb-4">
          <label className="block text-sm font-medium mb-2">Customer</label>
          <select
            className="w-full p-2 border border-gray-300 rounded-lg"
            value={selectedCustomer ? selectedCustomer.id : ""}
            onChange={(e) => {
              const selectedCustomerId = e.target.value;
              const customer = customers.find((c) => c.id === selectedCustomerId);
              setSelectedCustomer(customer); // Update selectedCustomer state
            }}
            required
          >
            <option value="" disabled>Select Customer</option>
            {customers.map((customer) => (
              <option key={customer.id} value={customer.id}>
                {customer.name}
              </option>
            ))}
          </select>
        </div>

        {/* Product Dropdown */}
        <div className="mb-4">
          <label className="block text-sm font-medium mb-2">Product</label>
          <select
            className="w-full p-2 border border-gray-300 rounded-lg"
            value={selectedProduct ? selectedProduct.id : ""}
            onChange={(e) =>
              setSelectedProduct(
                products.find((product) => product.id === e.target.value)
              )
            }
            required
          >
            <option value="" disabled>Select Product</option>
            {products.map((product) => (
              <option key={product.id} value={product.id}>
                {product.name}
              </option>
            ))}
          </select>
        </div>

        {/* Quantity Input */}
        <div className="mb-4">
          <label className="block text-sm font-medium mb-2">Quantity</label>
          <input
            type="number"
            className="w-full p-2 border border-gray-300 rounded-lg"
            value={quantity}
            onChange={(e) => setQuantity(e.target.value)}
            required
          />
        </div>

        <button
          type="submit"
          className="w-full bg-blue-500 text-white p-2 rounded-lg hover:bg-blue-600"
        >
          {updateMode ? "Update Order" : "Create Order"}
        </button>
      </form>

      {/* Orders Table */}
      <div className="bg-white p-6 rounded-lg shadow-md">
        <h2 className="text-xl font-semibold mb-4">Orders List</h2>
        <table className="w-full border-collapse">
          <thead>
            <tr className="bg-gray-200">
              <th className="p-2 border border-gray-300">#</th>
              <th className="p-2 border border-gray-300">Customer</th>
              <th className="p-2 border border-gray-300">Product</th>
              <th className="p-2 border border-gray-300">Quantity</th>
              <th className="p-2 border border-gray-300">Price</th>
              <th className="p-2 border border-gray-300">Subtotal</th>
              <th className="p-2 border border-gray-300">Actions</th>
            </tr>
          </thead>
          <tbody>
            {orders.map((order, index) => (
              <tr key={order.id} className="hover:bg-gray-50">
                <td className="p-2 border border-gray-300 text-center">{index + 1}</td>
                <td className="p-2 border border-gray-300 text-center">
                  {order.customerName}
                </td>
                <td className="p-2 border border-gray-300 text-center">
                  {order.productName}
                </td>
                <td className="p-2 border border-gray-300 text-center">{order.quantity}</td>
                <td className="p-2 border border-gray-300 text-center">
                  ${order.price}
                </td>
                <td className="p-2 border border-gray-300 text-center">${order.subtotal}</td>
                <td className="p-2 border border-gray-300 text-center">
                  <button
                    onClick={() => handleUpdateOrder(order)}
                    className="bg-yellow-500 text-white px-3 py-1 rounded-lg mr-2 hover:bg-yellow-600"
                  >
                    Update
                  </button>
                  <button
                    onClick={() => handleDeleteOrder(order.id)}
                    className="bg-red-500 text-white px-3 py-1 rounded-lg hover:bg-red-600"
                  >
                    Delete
                  </button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>

      {/* Generate PDF Button */}
      <div className="mt-6">
        <button
          onClick={handleGeneratePDF}
          className="w-full bg-green-500 text-white p-2 rounded-lg hover:bg-green-600"
        >
          Generate PDF
        </button>
      </div>

      {/* Clear Orders Button */}
      <div className="mt-4">
        <button
          onClick={handleClearOrders}
          className="w-full bg-red-500 text-white p-2 rounded-lg hover:bg-red-600"
        >
          Clear All Orders
        </button>
      </div>
    </div>
  );
};

export default OrderManagement;