import api from "../api/api";


export const getNotifications=()=>{

return api.get("/notifications");

};


export const markNotificationRead=(id)=>{

return api.patch(
`/notifications/${id}`
);

};