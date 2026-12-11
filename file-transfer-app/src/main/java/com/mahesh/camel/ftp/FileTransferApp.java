package com.mahesh.camel.ftp;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication(scanBasePackages = "com.mahesh.camel")
public class FileTransferApp {

	public static void main(String[] args) throws Exception {
		// Old Code : SpringApplication.run(DmApplication.class, args);
		System.setProperty("jdk.xml.enableExtensionFunctions","true");
		SpringApplicationBuilder builder = new SpringApplicationBuilder(FileTransferApp.class);
		builder.headless(false);
		ConfigurableApplicationContext context = builder.run(args);
	}
}
