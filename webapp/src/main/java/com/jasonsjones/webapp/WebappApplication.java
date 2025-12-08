package com.jasonsjones.webapp;

import java.util.logging.Logger;

import javax.sql.DataSource;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.jasonsjones.webapp.entities.User;
import com.jasonsjones.webapp.services.AuthenticationInfoService;
import com.jasonsjones.webapp.services.UserService;

@SpringBootApplication
public class WebappApplication implements CommandLineRunner {

	private static final Logger log = Logger.getLogger(WebappApplication.class.getName());
	private final DataSource dataSource;
	private final UserService userService;
	private final AuthenticationInfoService authenticationInfoService;


	public WebappApplication(DataSource dataSource, UserService userService, AuthenticationInfoService authenticationInfoService) {
		this.dataSource = dataSource;
		this.userService = userService;
		this.authenticationInfoService = authenticationInfoService;
	}

	public static void main(String[] args) {
		SpringApplication.run(WebappApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		log.info("DataSource = " + dataSource);
		log.info("Seeding database with new users.");

		User user1 = userService.createUser("John", "Woo", "john.woo@example.com");
		authenticationInfoService.addAuthInfo(user1.getId(), "seed-default-password");

		User user2 = userService.createUser("Josh", "Long", "josh.long@example.com");
		authenticationInfoService.addAuthInfo(user2.getId(), "seed-default-password");

		User user3 = userService.createUser("Jeff", "Dean", "jeff.dean@example.com");
		authenticationInfoService.addAuthInfo(user3.getId(), "seed-default-password");

		User user4 = userService.createUser("Alice", "Smith", "alice.smith@example.com");
		authenticationInfoService.addAuthInfo(user4.getId(), "seed-default-password");

		User user5 = userService.createUser("Bob", "Johnson", "bob.johnson@example.com");
		authenticationInfoService.addAuthInfo(user5.getId(), "seed-default-password");

		log.info("There are now " + userService.getUserCount() + " users in the database.");
	}
}
