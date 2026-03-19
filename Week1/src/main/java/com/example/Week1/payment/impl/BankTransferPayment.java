package com.example.Week1.payment.impl;

import com.example.Week1.payment.IPaymentMethod;
import org.springframework.stereotype.Component;

@Component("bankTransfer")
public class BankTransferPayment implements IPaymentMethod {
    @Override
    public  void pay(double amount){
        System.out.println(" Currently transferring "+ amount+ " VND");
    }
    @Override
    public String getMethodName(){
        return "BankTransferPayment";
    }
}
