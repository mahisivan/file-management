package com.mahesh.camel.ftp.util;

import java.util.Locale;

import org.springframework.context.MessageSource;
import org.springframework.context.MessageSourceAware;
import org.springframework.stereotype.Component;

@Component
public class MessageUtil implements MessageSourceAware {

    private static MessageSource messageSource;

    @Override
    public void setMessageSource(MessageSource source) {
        MessageUtil.messageSource = source;
    }

    public static String getMessage(String key) {
        return messageSource.getMessage(key, null, Locale.getDefault());
    }
    
    public static Throwable getRootCause(Throwable exception) {
		Throwable rootCause = exception;
		while (rootCause.getCause() != null && rootCause.getCause() != rootCause) {
			rootCause = rootCause.getCause();
		}
		return rootCause;
	}
}
