package com.power.powerreading.dto;

import java.time.LocalDateTime;

import com.power.powerreading.entity.Payment;

public class PaymentResponse {

    private Long paymentId;

    private String transactionId;

    private String billNumber;

    private Double amount;

    private String paymentMethod;

    private LocalDateTime paymentDate;

    private String status;

	private Long billId;

    public PaymentResponse(Payment payment) {

        this.paymentId = payment.getPaymentId();

        this.transactionId = payment.getTransactionId();

        this.billNumber = payment.getBill().getBillNumber();

        this.amount = payment.getAmount();

        this.paymentMethod = payment.getPaymentMethod();

        this.paymentDate = payment.getPaymentDate();

        this.status = payment.getStatus().name();
        
        if(payment.getBill()!=null){
            this.billId =
                 payment.getBill().getBillId();
        }
    }

    public Long getPaymentId() {
        return paymentId;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getBillNumber() {
        return billNumber;
    }

    public Double getAmount() {
        return amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    public String getStatus() {
        return status;
    }
    public Long getBillId() {
        return billId;
    }
}