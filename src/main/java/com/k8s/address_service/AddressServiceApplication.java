package com.k8s.address_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import lombok.extern.slf4j.Slf4j;

@SpringBootApplication
@Slf4j
public class AddressServiceApplication {

	public static void main(String[] args) {
		log.info("Starting Address Service");
		SpringApplication.run(AddressServiceApplication.class, args);
	}

}
