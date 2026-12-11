package com.mahesh.camel.ftp.util;

import java.io.StringReader;
import java.io.StringWriter;
import java.util.Map;
import java.util.Map.Entry;

import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;

import org.apache.commons.lang3.StringUtils;
import org.springframework.core.io.ClassPathResource;

import com.mahesh.cf.customexeception.AppBaseExceptionLogger;
import com.mahesh.cf.encryption.service.PasswordService;

public class XslTransformUtil {
	
	public static final String XSLT_FILE_PATH = "XSLT_FILE_PATH";

	private XslTransformUtil() {

	}

	/**
	 * Method to perform XSL transformation
	 * @param xmlContent
	 * @param xslParamMap
	 * @return
	 */
	public static String performXslTransform(String xmlContent, Map<String,String> xslParamMap) {
		try 
		{
			String xsltFile = xslParamMap.get(XSLT_FILE_PATH);
			if(StringUtils.isEmpty(xsltFile)) {
				throw new RuntimeException("XSLT File Path is invalid");
			}
			TransformerFactory factory = TransformerFactory.newInstance();
			StreamSource xslSource = new StreamSource(new ClassPathResource(xsltFile).getInputStream());
			Transformer transformer = factory.newTransformer(xslSource);
			//Setting parameters
			var itr = xslParamMap.entrySet().iterator();
			while (itr.hasNext()) {
				Entry<String, String> entry = itr.next();
				transformer.setParameter(entry.getKey(), entry.getValue());
				AppBaseExceptionLogger.printInfoMessage(entry.getKey(), entry.getValue());
			}
			StringWriter writer = new StringWriter();
			transformer.transform(new StreamSource(new StringReader(xmlContent)), new StreamResult(writer));
			return writer.toString();
		} catch (Exception e) {
			throw new RuntimeException("XSLT transformation failed", e);
		}
	}
	
	/**
	 * Method to perform encryption
	 * @param xslPath
	 * @param xslParamMap
	 */
	public static String encryptPassword(String plainPswd, String encryptionMethod) {
		if (encryptionMethod == null || encryptionMethod.isBlank()) {
			throw new IllegalArgumentException("Encryption algorithm is missing");
		}
		PasswordService passwordService = new PasswordService();
		passwordService.setAlgorithm(encryptionMethod);
		return passwordService.encryptData(plainPswd);
	}
}
