package com.mahesh.camel.ftp;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication(scanBasePackages = "com.mahesh.camel")
public class FileTransferApplication {

	public static void main(String[] args) throws Exception {
		// Old Code : SpringApplication.run(DmApplication.class, args);
		SpringApplicationBuilder builder = new SpringApplicationBuilder(FileTransferApplication.class);
		builder.headless(false);
		ConfigurableApplicationContext context = builder.run(args);
	}
}
