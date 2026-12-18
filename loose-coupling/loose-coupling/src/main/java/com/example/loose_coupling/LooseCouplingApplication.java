package com.example.loose_coupling;

import org.apache.catalina.User;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LooseCouplingApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(LooseCouplingApplication.class, args);
	}

//	UserService userService = new UserService();	// tight coupling (need to create user service object here)

	// now loose coupling achieved in user service
	// but problem is who will create objects, somewhere we still need to create objects
	// in big projects - hundreds of objects, thousands of dependencies - this object creation code becomes a mess
//	UserService userService = new UserService(new MySQLDatabse());
	UserService userService = new UserService(new PostgresDatabase());

	@Override
	public void run(String... args) throws Exception {
		userService.saveUser("Amitesh is the user");
	}

	// now we move to spring core
}
