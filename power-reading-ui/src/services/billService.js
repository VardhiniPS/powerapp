import api from "../api/api";



export const getMyBills = async () => {


	const response =
		await api.get("/bills/my");


	return response.data;

};




export const getBillById = async (id) => {


	//const response =
		//await api.get(`/bills/${id}`);


	//return response.data;
	return api.get(
	        `/bills/${id}`
	    );

};





export const downloadBill = async (id) => {


	const response =
		await api.get(

			`/bills/${id}/download`,

			{
				responseType: "blob"
			}

		);


	return response.data;

};