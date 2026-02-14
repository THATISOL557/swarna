package com.sscoders.swarna;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class SwarnaApplication {

	public static void main(String[] args) {
		SpringApplication.run(SwarnaApplication.class, args);
	}

}
