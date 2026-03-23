package com.amalvadkar.qms;

import org.springframework.boot.SpringApplication;

public class TestQmsserviceapiApplication {

	public static void main(String[] args) {
		SpringApplication.from(QmsserviceapiApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
