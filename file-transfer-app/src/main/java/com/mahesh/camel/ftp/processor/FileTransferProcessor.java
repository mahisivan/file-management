package com.mahesh.camel.ftp.processor;

import java.io.File;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;

import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.springframework.stereotype.Component;

import com.mahesh.camel.ftp.enums.FtpProtocol;
import com.mahesh.camel.ftp.vo.FileTransferVO;
import com.mahesh.cf.customexeception.AppBaseExceptionLogger;

@Component
public class FileTransferProcessor implements Processor {

	public void process(Exchange exchange) throws Exception {
		FileTransferVO request = exchange.getIn().getBody(FileTransferVO.class);
		if (request == null) {
			throw new IllegalArgumentException("A file transfer request is required");
		}

		String action = required(request.getAction(), "Action").toLowerCase(Locale.ROOT);
		if (!action.equals("upload") && !action.equals("download")) {
			throw new IllegalArgumentException("Action must be 'upload' or 'download'");
		}
		if (request.getProtocol() == null) {
			throw new IllegalArgumentException("Protocol must be FTP or SFTP");
		}

		String host = required(request.getServerId(), "ServerId");
		if (!host.matches("[A-Za-z0-9.-]+")) {
			throw new IllegalArgumentException("ServerId must be a hostname or IPv4 address");
		}
		Integer port = request.getPort();
		if (port == null || port < 1 || port > 65535) {
			throw new IllegalArgumentException("Port must be between 1 and 65535");
		}
		String username = required(request.getUsername(), "Username");
		String password = required(request.getPassword(), "Password");

		String remoteDirectory = required(
				action.equals("upload") ? request.getDestinationDirectoryPath() : request.getSourceDirectoryPath(),
				action.equals("upload") ? "DestinationDirectoryPath" : "SourceDirectoryPath");
		String protocol = request.getProtocol() == FtpProtocol.SFTP ? "sftp" : "ftp";
		String remoteEndpoint = protocol + "://" + host + ":" + port + "/"
				+ encodeRemotePath(remoteDirectory)
				+ "?username=" + encodeQueryValue(username)
				+ "&password=" + encodeQueryValue(password)
				+ "&binary=true&disconnect=true";

		exchange.getIn().setHeader("transferAction", action);
		if (action.equals("upload")) {
			Path sourceDirectory = Paths.get(required(request.getSourceDirectoryPath(), "SourceDirectoryPath"));
			if (!Files.isDirectory(sourceDirectory)) {
				throw new IllegalArgumentException("SourceDirectoryPath must be an existing local directory");
			}
			exchange.getIn().setBody(filesToUpload(sourceDirectory, request.getFileName()));
			exchange.getIn().setHeader("transferEndpoint", remoteEndpoint);
			return;
		}

		String fileName = validateFileName(request.getFileName());
		Path destinationDirectory = Paths.get(
				required(request.getDestinationDirectoryPath(), "DestinationDirectoryPath")).toAbsolutePath();
		Files.createDirectories(destinationDirectory);

		exchange.getIn().setHeader("transferEndpoint",
				remoteEndpoint + "&fileName=" + encodeQueryValue(fileName));
		exchange.getIn().setHeader("localEndpoint",
				destinationDirectory.toUri().toString() + "?fileName=" + encodeQueryValue(fileName));
	}

	private List<File> filesToUpload(Path directory, String fileName) throws Exception {
		List<File> files = new ArrayList<>();
		if (fileName != null && !fileName.trim().isEmpty()) {
			Path file = directory.resolve(validateFileName(fileName));
			if (!Files.isRegularFile(file)) {
				throw new IllegalArgumentException("FileName does not identify a file in SourceDirectoryPath");
			}
			files.add(file.toFile());
		} else {
			try (Stream<Path> paths = Files.list(directory)) {
				paths.filter(Files::isRegularFile).map(Path::toFile).forEach(files::add);
			}
		}
		if (files.isEmpty()) {
			throw new IllegalArgumentException("No files were found in SourceDirectoryPath");
		}
		return files;
	}

	private String validateFileName(String fileName) {
		String value = required(fileName, "FileName");
		if (value.equals(".") || value.equals("..") || value.contains("/") || value.contains("\\")) {
			throw new IllegalArgumentException("FileName must be a file name, not a path");
		}
		return value;
	}

	private String encodeRemotePath(String directory) {
		String normalized = directory.replace('\\', '/');
		while (normalized.startsWith("/")) {
			normalized = normalized.substring(1);
		}
		String[] segments = normalized.split("/", -1);
		for (int i = 0; i < segments.length; i++) {
			segments[i] = encodeQueryValue(segments[i]);
		}
		return String.join("/", segments);
	}

	private String encodeQueryValue(String value) {
		return URLEncoder.encode(value, StandardCharsets.UTF_8).replace("+", "%20");
	}

	private String required(String value, String fieldName) {
		if (value == null || value.trim().isEmpty()) {
			throw new IllegalArgumentException(fieldName + " is required");
		}
		return value.trim();
	}
}