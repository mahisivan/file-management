package com.mahesh.camel.ftp.routes;

import org.apache.camel.Exchange;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import org.apache.camel.component.file.GenericFile;

import com.mahesh.camel.ftp.processor.FileTransferProcessor;

@Component
public class FileTransferCamelRoute extends RouteBuilder {

	@Autowired
	private FileTransferProcessor processor;

	@Override
	public void configure() throws Exception {
		from("direct:fileTransferAction")
				.process(processor)
				.choice()
					.when(header("transferAction").isEqualTo("upload"))
						.split(body()).streaming()
							.setHeader(Exchange.FILE_NAME, simple("${body.name}"))
							.toD("${header.transferEndpoint}")
						.endChoice()
					.otherwise()
						.pollEnrich()
							.simple("${header.transferEndpoint}")
							.timeout(10000)
							.aggregationStrategy((original, downloaded) -> {
								if (downloaded == null) {
									original.getIn().setBody(null);
									return original;
								}
								Object body = downloaded.getIn().getBody();
								if (body instanceof GenericFile<?>) {
									body = ((GenericFile<?>) body).getBody();
								}
								original.getIn().setBody(body);
								return original;
							})
						.process(exchange -> {
							if (exchange.getIn().getBody() == null) {
								throw new IllegalStateException("File was not found on the FTP server");
							}
						})
						.toD("${header.localEndpoint}")
				.end();
	}
}