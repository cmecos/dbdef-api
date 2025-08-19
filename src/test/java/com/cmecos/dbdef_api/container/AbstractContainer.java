package com.cmecos.dbdef_api.container;

import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;

//@Testcontainers
public abstract class AbstractContainer {

	@Container
	@ServiceConnection
	static PostgreSQLContainer<?> container;

	static {
		container = new PostgreSQLContainer<>("postgres:latest");
		container.withReuse(true).start();
	}
}
