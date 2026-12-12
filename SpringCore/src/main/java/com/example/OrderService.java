package com.example;

import com.example.payment.PaymentService;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class OrderService implements InitializingBean {
    PaymentService paymentService;

    @Autowired
    public OrderService(@Qualifier("cp") PaymentService paymentService){
        this.paymentService = paymentService;
    }

//    @Autowired
//    @Qualifier("up")
//    public void setPaymentService(@Qualifier("up") PaymentService paymentService) {
//        this.paymentService = paymentService;
//    }

    public void placeOrder(){
        paymentService.pay();
        System.out.println("order placed");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("Bean is ready through initializing bean");
//        this method will automatically called after bean creation  and before bean methods called
//        ,
//    called initializing callback, to use for file read or adding values to object whatever here
    }

    //    this is through init method for above initialization callback approach
    // in App config we added as @Bean(initMethod = "start") for this class object creation
    public void start(){
        System.out.println("Bean is ready through init method");
    }

    @PreDestroy
    public void stop1(){
        System.out.println("Bean getting destroyed through PreDestroy approach1");
    }
}
