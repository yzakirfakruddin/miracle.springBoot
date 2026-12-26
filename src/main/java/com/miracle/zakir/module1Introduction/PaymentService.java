package com.miracle.zakir.module1Introduction;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RestController;

//@Component
public class PaymentService {
    public void pay(){
        System.out.println("paying...");
    }

    @PostConstruct
    public void afterInitialisation(){
        System.out.println("after payment service is intialised and before the service is used");
    }

    @PreDestroy
    public void beforeDestroy(){
        System.out.println("before payment service is destroyed");
    }
}
