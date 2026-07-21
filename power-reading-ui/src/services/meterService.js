import api from "../api/api";


export const getMyMeters = async () => {


	const response =
		await api.get("/meters/my");


	return response.data;

};




export const getMeterById = async (id) => {


	const response =
		await api.get(`/meters/${id}`);


	return response.data;

};