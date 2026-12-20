package com.example.spring_core;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan	// for getting configuration value using @ConfigurationPropeties
public class SpringCoreApplication implements CommandLineRunner {

    public static void main(String[] args) {
		SpringApplication.run(SpringCoreApplication.class, args);
	}

	// Method - 1
//	@Autowired	// Field injection is not recommended
//	private UserService userService;

	// Method - 2 (Constructor injection)
	private final UserService userService;

	// bean of user service given to this constructor (first bean is created)
	public SpringCoreApplication(UserService userService) {
		this.userService = userService;
	}

	@Override
	public void run(String... args) throws Exception {
		userService.saveUser("Amitesh is the user");
	}
}
