package com.kamlesh.eventsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EventsystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(EventsystemApplication.class, args);
		System.out.println("Event System Application started successfully.");
	}

}
