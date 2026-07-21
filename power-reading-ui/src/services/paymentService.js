import api from "../api/api";

export const payBill = async (
    billId,
    paymentMethod = "UPI"
) => {

    const response =
        await api.post(
            `/payments/${billId}`,
            {
                paymentMethod
            }
        );

    return response.data;
};

export const getPaymentHistory = async () => {

    const response =
        await api.get(
            "/payments/my"
        );

    return response.data;
};

export const getPaymentById = async (id) => {

    const response =
        await api.get(
            `/payments/${id}`
        );

    return response.data;
};