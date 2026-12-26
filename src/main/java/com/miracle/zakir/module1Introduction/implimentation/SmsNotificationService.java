package com.miracle.zakir.module1Introduction.implimentation;

import com.miracle.zakir.module1Introduction.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

//@Qualifier("sms")
//@ConditionalOnProperty(name = "notification.type", havingValue = "sms")
@Component
public class SmsNotificationService implements NotificationService {
    @Override
    public void sendNotification(String message) {
        System.out.println("Sms sending ...." + message);
    }
}
