import api from "../api/api";


const getUserDashboard = () => {
	return api.get("/dashboard/user");
};

const getAdminDashboard = () => {
    return api.get("/dashboard/admin");
};

export default {
    getUserDashboard,
    getAdminDashboard
};