package com.mahesh.camel.ftp.routes;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.mahesh.camel.ftp.processor.XsltProcessor;
import com.mahesh.cf.customexeception.AppBaseExceptionLogger;

@Component
public class XsltTransformCamelRoute extends RouteBuilder {
	
	@Autowired
	private XsltProcessor processor;
	
	@Override
	public void configure() throws Exception {	
		from("direct:transformXSLT_Action").process(processor)
        .log("Received input for XSLT transformation")
        .process(exchange -> {
        	AppBaseExceptionLogger.printInfoMessage("Before transformation headers",exchange.getIn().getHeaders());
        	AppBaseExceptionLogger.printInfoMessage("Before transformation:",exchange.getIn().getBody(String.class));
        })
        .to("xslt:template/RequestTemplateTwo.xsl")
        .process(exchange -> {
        	AppBaseExceptionLogger.printInfoMessage("After transformation headers",exchange.getIn().getHeaders());
        	AppBaseExceptionLogger.printInfoMessage("After transformation:",exchange.getIn().getBody(String.class));
        });
	}
}