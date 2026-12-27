package com.miracle.zakir.module1Introduction;

import com.miracle.zakir.module1Introduction.interfaces.Frosting;
import com.miracle.zakir.module1Introduction.interfaces.Syrup;
import org.springframework.stereotype.Component;

@Component
public class CakeBaker {

    final Frosting frosting;
    final Syrup syrup;

    public CakeBaker(Frosting frosting, Syrup syrup) {
        this.frosting = frosting;
        this.syrup = syrup;
    }

    public void bakeCake(){
        frosting.getFrostingType();
        syrup.getSyrupType();
    }
}
