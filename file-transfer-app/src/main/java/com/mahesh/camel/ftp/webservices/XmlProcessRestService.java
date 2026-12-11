package com.mahesh.camel.ftp.webservices;

import org.apache.camel.ProducerTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mahesh.camel.ftp.util.MessageUtil;

@RestController
@RequestMapping("/api/xmlProcessRestServiceAPI")
public class XmlProcessRestService {

	@Autowired
	private ProducerTemplate producerTemplate;
	
	/**
	 * Process XML request
	 */
	@PostMapping(value = "/transform",  consumes = MediaType.APPLICATION_XML_VALUE, produces = MediaType.APPLICATION_XML_VALUE)
	public ResponseEntity<String> xmlProcessService(@RequestBody String xmlContent) {
		try {
			String response = producerTemplate.requestBody("direct:transformXSLT_Action",xmlContent,String.class);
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
