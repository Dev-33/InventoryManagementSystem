// import axios from "axios";

// const API_BASED_URL = "https://locahost:8000/";

// export const GetAllCategories  = async()=>{
// try {
//     const reponse = await axios.get(API_BASED_URL+)
// } catch (error) {
//     console.error("Error Fetching users:",error);
//     return [];
// }
// }





import axios from "axios";

const API_BASE_URL =  "http://localhost:8000/api/auth";

export const storeToken = (token)=>{
    console.log("🔹 Storing Token:", token); // ✅ Debugging log
    localStorage.setItem("jwtToken",token);
};


export const getToken = ()=>{
    return localStorage.getItem("jwtToken");
};

export const removeToken = ()=>{
    localStorage.removeItem("jwtToken");
};


export const signup = async(userData)=>{
    try {
        const response = await axios.post(`${API_BASE_URL}/signup`,userData);
        return response.data;
        
    } catch (error) {
        throw error.response ? error.response.data : error;
    }
}

export const login = async (credentials) => {
    try {
        const response = await axios.post(`${API_BASE_URL}/login`, credentials);
        console.log("🔹 Login Response:", response.data); // ✅ Debugging log

        if (response.data.accessToken) { // ✅ Fix: Use correct token key
            storeToken(response.data.accessToken);
            return response.data;
        } else {
            throw new Error("❌ Invalid token received!");
        }
    } catch (error) {
        console.error("🔹 Login Error:", error.response ? error.response.data : error);
        throw error.response ? error.response.data : { error: "❌ Login failed!" };
    }
};
