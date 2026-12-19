package io.github.pestrowiczszymon.dynostream;

import org.springframework.boot.SpringApplication;

public class TestDynoStreamApplication {

	public static void main(String[] args) {
		SpringApplication.from(DynoStreamApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
