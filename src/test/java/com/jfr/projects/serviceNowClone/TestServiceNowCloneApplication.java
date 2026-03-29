package com.jfr.projects.serviceNowClone;

import org.springframework.boot.SpringApplication;

public class TestServiceNowCloneApplication {

	public static void main(String[] args) {
		SpringApplication.from(ServiceNowCloneApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
