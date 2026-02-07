package com.codewithmosh.storemaven;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service // tell t o
public class OrderService {
    private  PaymentService paymentService;

    public  OrderService(PaymentService paymentService,int x){

    }
    @Autowired // if have multiable constructor
    public OrderService(PaymentService paymentService) {
    this.paymentService = paymentService;
    }

    public void placeOrder(){
        //TODO: order Process
        //wrong
        paymentService.processPayment(5.55);


    }


    //setter
//    public void setPaymentService(PaypalPaymentService paymentService) {
//        this.paymentService = paymentService;
//    }
}
