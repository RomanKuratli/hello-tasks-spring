package ch.romkur.hello_tasks_spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@SpringBootApplication
public class HelloTasksApplication {

	public static void main(String[] args) {

		SpringApplication.run(HelloTasksApplication.class, args);
	}

}
