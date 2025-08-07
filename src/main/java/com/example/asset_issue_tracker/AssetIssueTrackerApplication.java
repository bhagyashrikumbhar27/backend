package com.example.asset_issue_tracker;

import com.example.asset_issue_tracker.model.Role;
import com.example.asset_issue_tracker.model.User;
import com.example.asset_issue_tracker.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AssetIssueTrackerApplication {

	public static void main(String[] args) {
		SpringApplication.run(AssetIssueTrackerApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(UserRepository userRepository) {
		return args -> {
			User user = new User();
			user.setUsername("employee");
			user.setPassword("password"); // In a real app, hash this!
			user.setEmail("employee@test.com");
			user.setRole(Role.EMPLOYEE);
			userRepository.save(user);
		};
	}
}
