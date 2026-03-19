package com.example.Week1.payment.impl;

import com.example.Week1.payment.IPaymentMethod;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


@Component
@Primary
public class MoMoPayment implements IPaymentMethod {
    @Override
   public  void pay(double amount){
       System.out.println(" Currently transferring "+ amount + " VND");
   }
    @Override
   public String getMethodName(){
       return "MoMoPayment";
   }
}
