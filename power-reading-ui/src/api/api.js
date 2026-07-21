import axios from "axios";

const api = axios.create({
    //baseURL: "http://localhost:8080/api",
	baseURL: import.meta.env.VITE_API_URL,
    headers: {
        "Content-Type": "application/json"
    }
});

api.interceptors.request.use(
    (config) => {
        const token = localStorage.getItem("token");
        if (token) {
            config.headers.Authorization = `Bearer ${token}`;
        }
        return config;
    },
    (error) => Promise.reject(error)
);

export const loginUser = (credentials) => {
    return api.post("/auth/login", credentials);
};

export const registerUser = (userData) => {
    return api.post("/auth/register", userData);
};

export const getProfile = () => {
    return api.get("/users/profile");
};

export const updateProfile = (userData) => {
    return api.put("/users/profile", userData);
};

export const getMyReadings = ()=>{
	return api.get("/readings");	
}

export const downloadInvoice = (id) => {
	return api.get(
		`/bills/${id}/invoice`,
		{
			responseType: "blob"
		}
	);
};

export const getBills = () => {
    return api.get("/bills");
};

export const getBillById = (id) => {
    return api.get(`/bills/${id}`);
};

export const payBill = (id, paymentMethod = "UPI") => {
    return api.post(
        `/payments/${id}`,
        {
            paymentMethod
        }
    );
};
export const getPaymentHistory = () => {
	return api.get("/payments/my");
};

export const getPaymentById = (id) => {
	return api.get(`/payments/${id}`);
};

export default api;