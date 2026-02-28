package com.duoc.ms_monitor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class MsMonitorApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsMonitorApplication.class, args);
	}

}
