package in.Ankit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "in.Ankit")
public class RestApiBookExampleApplication {

	public static void main(String[] args) {
		SpringApplication.run(RestApiBookExampleApplication.class, args);
	}

}
