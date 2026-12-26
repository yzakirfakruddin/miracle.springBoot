Beans:
		A bean is a simple java object which is:
			instantiated by spring
			configured by spring
			managed throughout its lifecycle by spring
			
		Using @Component above the class we tell the spring to make the object of the class and manage it throughout its lifecycle.
			Different annotations which user @Component as its base:
				@Service	// business logic
				@Repository	// database access
				@Controller	// web layer
				@RestController (this is the combination of @ResponseBody and @Controller)

		To use the object created by the spring we need to add @Autowired annotations to let spring know where the object needs to be injected
		
			EG:			
			@Component
			public class PaymentService {
				public void pay(){
					System.out.println("paying...");
				}
			}

			// used inside the other class where object is required
			@Autowired
			PaymentService paymentServiceObj;
		
		Another way to create a bean is using the @Configuration annotations on an configuration class and @Bean on top of each constructor this lets the spring know that beans are being initialised inside this class and which every class has bean annotation the object needs to created for that.
		
			EG:
			@Configuration
			public class AppConfig {
				@Bean
				PaymentService paymentService(){
					// additional logic can be added
					return new PaymentService();
				}
			}
	
IOC(Inversion Of Control) container (aka Application Context):
		It is know as object/bean factory it is responsible to build and manage the beans/objects lifecycle, it keeps track of all the objects created in the application
			@Component is used to let spring know whether object needs to be created for the particular class
			@Autowired is used to inject the dependency aka the object which were created using @Component
	
Bean Lifecycle:
		Bean Creation -> Dependency Injection -> Bean Initialization -> Bean is used -> Bean is distroyed
		This lifecycle is being handled by spring
		
		@PostConstruct - This annotation is used when a method needs to be called just before the bean is user
			
			EG:
			@PostConstruct
			public void afterInitialisation(){
				System.out.println("after payment service is intialised and before the service is used");
			}
			
		@PreDestroy - This annotation is used when a method needs to be called just before the bean is distroyed
		
			EG:
			@PreDestroy
			public void beforeDestroy(){
				System.out.println("before payment service is destroyed");
			}
			
Bean Scope:
		There are 5 types of scops as follows:
			Singleton(Default) - One instace per application, which means only one bean is creted for one class
			Prototype - New instace every time, which means new instance is created every time at bean injection
			request - One instance per HTTP/web request
			session - One instace per user session
			application - One instace per application, similar to Singleton but slightly different

Dependency Injection:
		Dependency Injection is a type of design pattern where an object receives its dependencies from outside, insted of creating them itself.
		
		EG:
		// Tight coupling
		NotificationService notificationServiceObj = new EmailNotificationService();
		notificationServiceObj.sendNotification("Hello");
		
		// Loose coupling via DI
		@Component
		public class EmailNotificationService implements NotificationService {
			@Override
			public void sendNotification(String message) {
				System.out.println("Email sending ...." + message);
			}
		}

		@Autowired
		NotificationService notificationServiceObj;		
		notificationServiceObj.sendNotification("Hello");
		
		Inection of an object in a class is known as dependency injection, @Autowired annotation is used to inject the object of the class
		
		Types of DI:
			Name			@Autowired			Usage
			Field			Required			Not recommended to use
			Setter			Required			Ok to use for optional
			Constructor		Optional			Recommended, best way
			
		**Reason why Constructor Inection is prefered is because we can add final keyword before the declaration of the object and now the object is made immutable.
			
			EG:
			// Feild
			@Autowired
			NotificationService notificationServiceObj;
			
			// Setter
			@Autowired
			public void setNotificationServiceObj(NotificationService notificationServiceObj) {
				this.notificationServiceObj = notificationServiceObj;
			}
			
			// Constructor
			final NotificationService notificationServiceObj;
			public Module1IntroductionApplication(NotificationService notificationService) {
				this.notificationServiceObj = notificationService;
			}
			
		Ways of resolving dipendency injection if multiple objects are of same type:
		Pricidence:
			ENV variables > Property file > Qualifier > Primary
			
			@Primary - we can use this annotation over a class and mark it as primary and let spring know we.
				EG:
				@Primary
				@Component
				public class EmailNotificationService implements NotificationService {}
				
			@Qualifier - we can use this annotation over the class and let the sping know which object needs to be called when using the constructor or setter injection.
				EG:
				@Qualifier("email")
				@Component
				public class EmailNotificationService implements NotificationService {}
				
				@Qualifier("sms")
				@Component
				public class SmsNotificationService implements NotificationService {}
				
				final NotificationService notificationServiceObj;
				public Module1IntroductionApplication(@Qualifier("sms") NotificationService notificationService) {
					this.notificationServiceObj = notificationService;
				}
				
			@ConditionalOnProperty - we can use this annotation over the class and let the sping know whether object for this class needs to be created or not through properties file or env variable.
				EG:
				// As email is defined in the properties file only EmailNotificationService object will be created
				notification.type=email
				
				@ConditionalOnProperty(name = "notification.type", havingValue = "email")
				@Component
				public class EmailNotificationService implements NotificationService {}
				
				@ConditionalOnProperty(name = "notification.type", havingValue = "sms")
				@Component
				public class SmsNotificationService implements NotificationService {}
				
		If you have multiple beans of same type and you would like to create object for all you can user Map to do.
			
			EG:
			@Autowired
			Map<String, NotificationService> notificationServicesObj = new HashMap<>();
			
			for (var entry : notificationServicesObj.entrySet()) {
				System.out.println(entry.getKey());
				entry.getValue().sendNotification("Hello");
			}
