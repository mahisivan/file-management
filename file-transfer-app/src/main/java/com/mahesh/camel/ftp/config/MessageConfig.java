package com.mahesh.camel.ftp.config;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;

@Configuration
public class MessageConfig {
	
    @Value("${server.servlet.context-path}")
	private String contextPath;

    @Bean(value = "messageSource")
    public MessageSource messageSource() {
        ResourceBundleMessageSource source =  new ResourceBundleMessageSource();
        source.setBasename("i8n/messages");
        source.setDefaultEncoding("UTF-8");
        source.setUseCodeAsDefaultMessage(true);
        return source;
    }
    
    @Bean
    public OpenAPI openAPI() {
        OpenAPI openAPIVO = new OpenAPI();
        Info infoVO = new Info();
        infoVO.title("My FileManager API");
        infoVO.version("1.0");
        infoVO.description("Spring Boot 4.0.0 API Documentation");
        openAPIVO.setInfo(infoVO);
        openAPIVO.servers(Collections.singletonList(
                new Server().url(contextPath).description("FileManager WebServices URL")
        ));
        return openAPIVO;
    }
}