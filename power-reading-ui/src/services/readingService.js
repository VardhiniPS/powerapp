import api from "../api/api";

export const getMyReadings = async () => {
	const response = await api.get("/readings/my");
	return response.data;
};

export const getMeterReadings = async (meterId) => {
	const response = await api.get(`/readings/meter/${meterId}`);
	return response.data;
};
export const uploadReadingImage = async(formData)=>{
    const response = await api.post("/readings/upload",formData,
        {
            headers:{"Content-Type":"multipart/form-data"}
        }
    );
    return response.data;
};