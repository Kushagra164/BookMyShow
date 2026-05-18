package com.low_level_design.practice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class PracticeApplication {

	public static void main(String[] args) {
		// PostgreSQL rejects deprecated "Asia/Calcutta"; JVM on Windows often uses that alias
		TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));
		SpringApplication.run(PracticeApplication.class, args);
	}

}
