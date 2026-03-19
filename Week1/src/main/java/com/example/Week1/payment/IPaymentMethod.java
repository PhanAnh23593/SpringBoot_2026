package com.example.Week1.payment;

public interface IPaymentMethod {
    void pay(double amount);
    String getMethodName();
}
