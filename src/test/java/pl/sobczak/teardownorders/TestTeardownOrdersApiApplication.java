package pl.sobczak.teardownorders;

import org.springframework.boot.SpringApplication;

public class TestTeardownOrdersApiApplication {

	public static void main(String[] args) {
		SpringApplication.from(TeardownOrdersApiApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
