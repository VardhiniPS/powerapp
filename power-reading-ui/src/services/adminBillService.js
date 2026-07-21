import api from "../api/api";


export const getAllAdminBills = () =>{
    return api.get("/admin/bills");
};


export const generateBill = (readingId)=>{
    return api.post(`/admin/bills/${readingId}`);
};