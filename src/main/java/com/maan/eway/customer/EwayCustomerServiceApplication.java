package com.maan.eway.customer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.maan.eway")
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.maan.eway.service")
@EnableJpaRepositories(basePackages = "com.maan.eway.repository")
@EntityScan(basePackages = "com.maan.eway.entity")
public class EwayCustomerServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(EwayCustomerServiceApplication.class, args);
	}

}