package com.example;

import com.example.config.WebConfig;
import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.Wrapper;
import org.apache.catalina.startup.Tomcat;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import java.io.File;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws LifecycleException {



        Tomcat tomcat = new Tomcat();
        tomcat.setPort(8080);
        tomcat.getConnector();

//        required which application context to be used by the DispatcherServlet
        String contextPath = "";
        String docBase = new File("src/main/webapp").getAbsolutePath();
    // Trigger the creation of the default connector

        Context tomcatContext = tomcat.addContext(contextPath, docBase);

        AnnotationConfigWebApplicationContext context = new AnnotationConfigWebApplicationContext();
        context.register(WebConfig.class);
//        dispatcher servlet to handle all requests and register it with the tomcat server
        DispatcherServlet dispatcherServlet = new DispatcherServlet((context));
        tomcat.addServlet(tomcatContext, "dispatcherServlet", dispatcherServlet);
        tomcatContext.addServletMappingDecoded("/", "dispatcherServlet");


        tomcat.start();
        System.out.println("Server started on http://localhost:8080");

        // keep tomcat alive and wait for requests
        tomcat.getServer().await();




    }
}