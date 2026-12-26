package com.miracle.zakir.module1Introduction;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    PaymentService paymentService(){
        // additional logic can be added
        return new PaymentService();
    }
}
