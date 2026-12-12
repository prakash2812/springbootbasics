package in.strike.SpringBootCoreDemo2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;

@SpringBootApplication
public class SpringBootCoreDemo2Application {

	public static void main(String[] args) {
		ApplicationContext context =
		SpringApplication.run(SpringBootCoreDemo2Application.class, args);

//		PaymentGateway gateway = context.getBean(PaymentGateway.class);
//
//		gateway.run();
	}


}
