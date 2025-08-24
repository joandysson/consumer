package com.toolz.consumer;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.test.context.ActiveProfiles;

import org.springframework.test.context.TestPropertySource;

@SpringBootTest
@ActiveProfiles("test")
@TestPropertySource(properties = {"security.user.username=testuser", "security.user.password=testpassword", "SPRING_APPLICATION_NAME=consumer"})
class ConsumerApplicationTests {

	@Test
	void contextLoads() {
	}

}
