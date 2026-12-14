package com.example;

import com.example.payment.CardPayment;
import com.example.payment.PaymentService;
import com.example.payment.UpiPayment;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


@Component
@ComponentScan("com.example")
public class AppConfig {
//    @Bean
//    @Qualifier
//    public PaymentService createCardPayment(){
//        return new CardPayment();
//    }

//    @Bean
//    @Qualifier
//    public PaymentService createUpiPayment(){
//        return new UpiPayment();
//    }
//
//     @Bean(initMethod="start", destroyMethod= "stop")
//    @Qualifier("cardPayment")
//    public OrderService createOrderService(@Qualifier("createUpiPayment") PaymentService paymentService){
//        // in case no constructor of OrderService only setter method then
//        // PaymentService paymentService = createCardPayment();
//        // OrderService orderService = new OrderService();
//        // orderService.setPaymentService(paymentService);
//        // return orderService
//
//        // when we don't have autowired annotation at constructor then we don't need to pass parameter to constructor
//        return new OrderService(paymentService);
//    }

}
