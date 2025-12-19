package com.basicauth.basicauth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;


@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class BasicauthApplication {

	public static void main(String[] args) {
		SpringApplication.run(BasicauthApplication.class, args);
	}

}
