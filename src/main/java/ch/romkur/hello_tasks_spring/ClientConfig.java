package ch.romkur.hello_tasks_spring;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class ClientConfig {
	@Bean
	public RestClient todoClient() {
		return RestClient.create("http://127.0.0.1:8000");
	}
}
