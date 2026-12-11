package com.mahesh.camel.ftp.routes;

import org.apache.camel.Exchange;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.component.file.GenericFile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.mahesh.camel.ftp.processor.FileTransferProcessor;

@Component
public class FileTransferCamelRoute extends RouteBuilder {

	@Autowired
	private FileTransferProcessor processor;

	@Override
	public void configure() throws Exception {

		String headerTransferEndpoint = "${header." + FileTransferProcessor.TRANSFER_END_POINT + "}";
		String localTransferEndpoint = "${header." + FileTransferProcessor.LOCAL_END_POINT + "}";
		
		
		from("direct:fileTransfer_Action").process(processor).choice()
				// UPLOAD
				.when(header(FileTransferProcessor.TRANSFER_ACTION_HEADER).isEqualTo("upload")).split(body())
				.streaming().setHeader(Exchange.FILE_NAME, simple("${body.name}")).toD(headerTransferEndpoint)
				.endChoice()
				// DOWNLOAD
				.when(header(FileTransferProcessor.TRANSFER_ACTION_HEADER).isEqualTo("download")).pollEnrich()
				.simple(headerTransferEndpoint).timeout(10000).aggregationStrategy((original, downloaded) -> {
					if (downloaded == null) {
						original.getMessage().setBody(null);
						return original;
					}
					Object body = downloaded.getMessage().getBody();
					if (body instanceof GenericFile<?>) {
						body = ((GenericFile<?>) body).getBody();
					}
					original.getMessage().setBody(body);
					return original;
				}).process(exchange -> {
					if (exchange.getMessage().getBody() == null) {
						throw new IllegalStateException("File was not found on the FTP server");
					}
				}).toD(localTransferEndpoint).end();
	}
}