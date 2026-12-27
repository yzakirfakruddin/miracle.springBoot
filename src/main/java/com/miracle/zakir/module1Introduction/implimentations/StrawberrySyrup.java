package com.miracle.zakir.module1Introduction.implimentations;

import com.miracle.zakir.module1Introduction.interfaces.Syrup;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "syrup.type", havingValue = "berry")
public class StrawberrySyrup implements Syrup {
    @Override
    public void getSyrupType() {
        System.out.println("Strawberry Syrup");
    }
}
