package dbrainlab.avenuecode;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class AvenuecodeApplication {

	public static void main(String[] args) {
		SpringApplication.run(AvenuecodeApplication.class, args);
	}

}
