package com.miracle.zakir.module1Introduction;

import com.miracle.zakir.module1Introduction.implimentation.EmailNotificationService;
import com.miracle.zakir.module1Introduction.implimentation.SmsNotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class Module1IntroductionApplication implements CommandLineRunner {

//	@Autowired
//	final NotificationService notificationServiceObj;
//
//	public Module1IntroductionApplication(@Qualifier("sms") NotificationService notificationService) {
//		this.notificationServiceObj = notificationService;
//	}

//	public NotificationService getNotificationServiceObj() {
//		return notificationServiceObj;
//	}
//	@Autowired
//	public void setNotificationServiceObj(NotificationService notificationServiceObj) {
//		this.notificationServiceObj = notificationServiceObj;
//	}
	@Autowired
	Map<String, NotificationService> notificationServicesObj = new HashMap<>();

	public static void main(String[] args) {
		SpringApplication.run(Module1IntroductionApplication.class, args);

	}

	@Override
	public void run(String... args) throws Exception {
//		NotificationService notificationServiceObj = new EmailNotificationService();
//		notificationServiceObj.sendNotification("Hello");

		for (var entry : notificationServicesObj.entrySet()) {
			System.out.println(entry.getKey());
			entry.getValue().sendNotification("Hello");
		}
	}
}
