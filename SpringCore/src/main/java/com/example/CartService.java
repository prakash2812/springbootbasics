package com.example;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import java.util.HashMap;
@Component
public class CartService implements BeanNameAware, ApplicationContextAware, DisposableBean {
    HashMap<Integer,String> mp;
    public CartService(){
        mp = new HashMap<>();
        System.out.println("cart service constructor called");
    }

    @Override
    public void setBeanName(String name) {
        System.out.println("bean Name " +name);
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        System.out.println("application context is" + applicationContext.getClass());
    }

    @PostConstruct
    public void start(){
        System.out.println("Bean is ready through post construct");
        mp.put(1, "arjun");
        mp.put(2, "prakash");
    }

    public void addToCart(){
        System.out.println("add to cart");
    }

    public String getValue(int key){
        System.out.println("Get key of " +key +" is: " + mp.get(key));
        return mp.get(key);
    }

//     this method should be called context.close() manually from main
    @Override
    public void destroy() throws Exception {
        mp.clear();
        System.out.println("Bean is getting destroyed through Disposable Bean approach");
    }

//  @Bean(initMethod="start", destroyMethod= "stop")
    public void stop(){
        mp.clear();
        System.out.println("Bean getting destroyed through destroy Method approach");
    }

//
    @PreDestroy
    public void stop1(){
        mp.clear();
        System.out.println("Bean getting destroyed through PreDestroy approach");
    }
}
