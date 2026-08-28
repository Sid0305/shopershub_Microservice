package com.tekpyramid.shopershub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class ShopershubApplication {

	public static void main(String[] args) {
		SpringApplication.run(ShopershubApplication.class, args);
	}

}
