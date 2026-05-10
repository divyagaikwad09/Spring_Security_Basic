package com.tka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class UserSecurityProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(UserSecurityProjectApplication.class, args);
		System.err.println("Spring Security APP Working .....");
	}

}
