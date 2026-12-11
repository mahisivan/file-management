package com.mahesh.camel.ftp.webservices;

import java.util.HashMap;
import java.util.Map;

import org.apache.camel.ProducerTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mahesh.camel.ftp.util.MessageUtil;
import com.mahesh.camel.ftp.util.XslTransformUtil;
import com.mahesh.cf.customexeception.AppBaseExceptionLogger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/xmlProcessRestServiceAPI")
@Tag(name="XmlProcessRest-API", description = "Service to perform XSL transformation using JAVA/CAMEL frameworks")
public class XmlProcessRestService {

	@Autowired
	private ProducerTemplate producerTemplate;
	
	/**
	 * Method to transform XSLT using Java
	 * @param customerId
	 * @param xmlContent
	 * @return
	 */
	@PostMapping(value = "/jtransform",  consumes = MediaType.APPLICATION_XML_VALUE, produces = MediaType.APPLICATION_XML_VALUE)
	@Operation(description = "Service to peform XSLT transformation using JAVA")
	public ResponseEntity<String> xsltJavaProcessService(@RequestHeader("X-Encryption-ID") String encryptionMethod,@RequestBody String xmlContent) {
		try {
			Map<String,String> xslParamMap = Map.of("algorithm",encryptionMethod,XslTransformUtil.XSLT_FILE_PATH,"template/RequestTemplateOne.xsl");
			AppBaseExceptionLogger.printInfoMessage("algorithm", encryptionMethod);
			AppBaseExceptionLogger.printInfoMessage("data", xmlContent);
			String response = XslTransformUtil.performXslTransform(xmlContent,xslParamMap);
			return ResponseEntity.ok(response);
		} catch (Exception ex) {
			Throwable rootCause = MessageUtil.getRootCause(ex);
			xmlContent = rootCause.getMessage() != null
					? rootCause.getMessage()
					: rootCause.getClass().getSimpleName();
			return ResponseEntity.status(500).body(xmlContent);
		}
	}
	
	/**
	 * Method to transform XSLT using Camel
	 * @param customerId
	 * @param xmlContent
	 * @return
	 */
	@PostMapping(value = "/ctransform",  consumes = MediaType.APPLICATION_XML_VALUE, produces = MediaType.APPLICATION_XML_VALUE)
	@Operation(description = "Service to peform XSLT transformation using CAMEL")
	public ResponseEntity<String> xsltCamelProcessService(@RequestHeader("X-Encryption-ID") String encryptionMethod,@RequestBody String xmlContent) {
		try {
			Map<String, Object> headers = new HashMap<>();
			headers.put("algorithm", encryptionMethod);
			String response = producerTemplate.requestBodyAndHeaders("direct:transformXSLT_Action",xmlContent,headers,String.class);
			return ResponseEntity.ok(response);
		} catch (Exception ex) {
			Throwable rootCause = MessageUtil.getRootCause(ex);
			xmlContent = rootCause.getMessage() != null
					? rootCause.getMessage()
					: rootCause.getClass().getSimpleName();
			return ResponseEntity.status(500).body(xmlContent);
		}
	}
}
