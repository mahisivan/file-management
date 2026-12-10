package com.mahesh.camel.ftp.util;

import java.io.File;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import com.mahesh.camel.ftp.enums.FtpActionEnum;
import com.mahesh.camel.ftp.vo.FileTransferVO;

import io.micrometer.common.util.StringUtils;

public class FtpServiceUtil {

    private FtpServiceUtil() {

    }

    /**
     * Method to provide validation
     * @param value
     * @param fieldName
     * @return
     */
	public static String requiredField(String value, String key) {
		String validationMsg = MessageUtil.getMessage(key);
		if(StringUtils.isBlank(validationMsg)||StringUtils.isEmpty(validationMsg)) {
			throw new IllegalArgumentException(validationMsg);
		}
		return value.trim();
	}

	/**
	 * Method to build remote end point
	 * @param ftpRequestVO
	 * @return
	 */
	public static String buildRemoteEndPoint(FileTransferVO ftpRequestVO) {
		StringBuilder message = new StringBuilder();
		if(FtpActionEnum.UPLOAD == ftpRequestVO.getAction()) {
			validateFolderExists(ftpRequestVO.getSourceDirectoryPath());
			message.append(ftpRequestVO.getProtocol().name().toLowerCase());
			message.append("://");
			message.append(ftpRequestVO.getServerId());
			message.append(":");
			message.append(ftpRequestVO.getPort());
			message.append("/");
			message.append(encodeDirectoryPath(ftpRequestVO.getDestinationDirectoryPath()));
			message.append("?username=");
			message.append(encodeQueryValue(ftpRequestVO.getUserName()));
			message.append("&password=");
			message.append(encodeQueryValue(ftpRequestVO.getPassword()));
			message.append("&binary=true&disconnect=true");
		}
		if(FtpActionEnum.DOWNLOAD == ftpRequestVO.getAction()) {
			message.append(ftpRequestVO.getProtocol().name().toLowerCase());
			message.append("://");
			message.append(ftpRequestVO.getServerId());
			message.append(":");
			message.append(ftpRequestVO.getPort());
			message.append("/");
			message.append(encodeDirectoryPath(ftpRequestVO.getSourceDirectoryPath()));
			message.append("?username=");
			message.append(encodeQueryValue(ftpRequestVO.getUserName()));
			message.append("&password=");
			message.append(encodeQueryValue(ftpRequestVO.getPassword()));
			message.append("&fileName=");
			message.append(encodeQueryValue(validateFileName(ftpRequestVO.getFileName())));
			message.append("&binary=true&disconnect=true");
		}
		return message.toString();
	}

	public static String buildLocalDownloadEndPoint(String destinationDirectoryPath) {
		String requiredDirectory = requiredField(destinationDirectoryPath, "INVALID_DESTINATION_DIRECTORY");
		try {
			Path destinationDirectory = Paths.get(requiredDirectory).toAbsolutePath();
			Files.createDirectories(destinationDirectory);
			return destinationDirectory.toUri().toString();
		} catch (Exception exception) {
			throw new IllegalArgumentException(
					"DestinationDirectoryPath could not be created: " + requiredDirectory,
					exception);
		}
	}

	/**
	 * Method to validate directory exists
	 * @param sourceDirectoryPath
	 */
	private static void validateFolderExists(String directoryPath) {
		Path sourceDirectory = Paths.get(directoryPath);
		if (!Files.isDirectory(sourceDirectory)) {
			throw new IllegalArgumentException("'".concat(directoryPath).concat("' must be an existing local directory"));
		}
	}

	/**
	 * Method to encode directory path
	 * @param directory
	 * @return
	 */
	private static String encodeDirectoryPath(String directory) {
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

	/**
	 * Method to encode Query Value
	 * @param value
	 * @return
	 */
	private static String encodeQueryValue(String value) {
		return URLEncoder.encode(value, StandardCharsets.UTF_8).replace("+", "%20");
	}

	/**
	 *
	 * @param directory
	 * @param fileName
	 * @return
	 * @throws Exception
	 */
	public static List<File> filesToUpload(Path directory, String fileName) throws Exception {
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

	/**
	 *
	 * @param fileName
	 * @return
	 */
	private static String validateFileName(String fileName) {
		String value = requiredField(fileName, "INVALID_FILENAME");
		if (value.equals(".") || value.equals("..") || value.contains("/") || value.contains("\\")) {
			throw new IllegalArgumentException("FileName must be a file name, not a path");
		}
		return value;
	}
}