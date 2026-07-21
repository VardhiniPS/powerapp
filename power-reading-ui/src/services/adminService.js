import api from "../api/api";


// USERS

export const getAllUsers = (page=0,size=10,sortBy="fullName")=>{
    return api.get(
        `/admin/users?page=${page}&size=${size}&sortBy=${sortBy}`
    );
};


export const deleteUser = (id)=>{
    return api.delete(`/admin/${id}`);
};


// BILLING

export const getAdminBills = ()=>{

    return api.get("/admin/bills");

};


export const generateBill = (readingId)=>{

    return api.post(
        `/admin/bills/${readingId}`
    );

};


// METER

export const assignMeter=(userId,meterData)=>{

    return api.post(
        `/admin/${userId}/meter`,
        meterData
    );

};


// DASHBOARD

export const getAdminDashboard=()=>{

    return api.get(
        "/dashboard/admin"
    );

};

export const getAdminUsers = (page=0,size=10,sortBy="fullName")=>{
    return api.get(
        `/admin/users?page=${page}&size=${size}&sortBy=${sortBy}`
    );
};