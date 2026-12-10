package com.mahesh.camel.ftp.config;

import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;

@Configuration
public class MessageConfig {

    @Bean(value = "messageSource")
    public MessageSource messageSource() {
        ResourceBundleMessageSource source =  new ResourceBundleMessageSource();
        source.setBasename("i8n/messages");
        source.setDefaultEncoding("UTF-8");
        source.setUseCodeAsDefaultMessage(true);
        return source;
    }
}