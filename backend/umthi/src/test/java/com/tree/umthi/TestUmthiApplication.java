package com.tree.umthi;

import org.springframework.boot.SpringApplication;

public class TestUmthiApplication {

	public static void main(String[] args) {
		SpringApplication.from(UmthiApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
