package com.jasonsjones.webapp;

import java.util.logging.Logger;

import javax.sql.DataSource;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.jasonsjones.webapp.entities.User;
import com.jasonsjones.webapp.services.UserService;

@SpringBootApplication
public class WebappApplication implements CommandLineRunner {

	private static final Logger log = Logger.getLogger(WebappApplication.class.getName());
	private final DataSource dataSource;
	private final UserService userService;


	public WebappApplication(DataSource dataSource, UserService userService) {
		this.dataSource = dataSource;
		this.userService = userService;
	}

	public static void main(String[] args) {
		SpringApplication.run(WebappApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		log.info("DataSource = " + dataSource);

		User user = userService.createUser("Ed", "Baldwin", "ed.baldwin@example.com");
		System.out.println("Created user: " + user);
		System.out.println("There are now " + userService.getUserCount() + " users in the database.");
	}
}
