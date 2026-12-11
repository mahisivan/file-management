package com.mahesh.camel.ftp.processor;

import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.springframework.stereotype.Component;

import com.mahesh.camel.ftp.util.XslTransformUtil;
import com.mahesh.cf.customexeception.AppBaseExceptionLogger;

@Component
public class XsltProcessor implements Processor {

	@Override
	public void process(Exchange exchange) throws Exception {
		//Read header from Request and pass as XSL parameter		
		String data = exchange.getIn().getBody(String.class);
		String encryptionMethod = exchange.getIn().getHeader("algorithm", String.class);
		String plainPswd = exchange.getContext().resolveLanguage("xpath").createExpression("//Request/LoginPassword/text()").evaluate(exchange, String.class);
		String encryptedPswd = XslTransformUtil.encryptPassword(plainPswd, encryptionMethod);		
		exchange.setVariable("encryptedPswd", encryptedPswd);
		exchange.setVariable("algorithm", encryptionMethod);
		AppBaseExceptionLogger.printInfoMessage("encryptionMethod", encryptionMethod);
		AppBaseExceptionLogger.printInfoMessage("data", data);
		return;
	}

}
