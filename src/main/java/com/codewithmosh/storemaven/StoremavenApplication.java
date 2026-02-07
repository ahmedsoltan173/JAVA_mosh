package com.codewithmosh.storemaven;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class StoremavenApplication {

    public static void main(String[] args) {


        ApplicationContext context= SpringApplication.run(StoremavenApplication.class, args);
        //ioc
        var orderService =context.getBean(OrderService.class);
        orderService.placeOrder();


        //setter
//        orderService.setPaymentService(new PaypalPaymentService());


        //Depency injection
//        var orderService=new OrderService(new StripePaymentService());
//        var orderService=new OrderService();
    }

}

