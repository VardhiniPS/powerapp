import api from "../api/api";

export const getConsumptionReport = () => {
	return api.get(
		"/reports/consumption"
	);
};
export const getBillingReport = () => {
	return api.get(
		"/reports/billing"
	);
};
export const getRevenueReport = () => {
	return api.get(
		"/reports/revenue"
	);
};