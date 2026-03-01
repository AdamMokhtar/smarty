package home.com.proj.smarty;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableCaching
@EnableFeignClients(basePackages = "home.com.proj.smarty.infrastructure")
public class SmartyApplication {

	public static void main(String[] args) {
		SpringApplication.run(SmartyApplication.class, args);
	}

}
