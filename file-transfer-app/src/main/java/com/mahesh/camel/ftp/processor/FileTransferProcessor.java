package com.mahesh.camel.ftp.processor;

import java.nio.file.Path;

import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.springframework.stereotype.Component;

import com.mahesh.camel.ftp.enums.FtpActionEnum;
import com.mahesh.camel.ftp.util.FtpServiceUtil;
import com.mahesh.camel.ftp.util.MessageUtil;
import com.mahesh.camel.ftp.vo.FileTransferVO;
import com.mahesh.cf.customexeception.AppBaseExceptionLogger;

@Component
public class FileTransferProcessor implements Processor {

	public static final String TRANSFER_ACTION_HEADER = "Transfer_Action";

	public static final String TRANSFER_END_POINT = "TransferEndPoint";

	public static final String LOCAL_END_POINT = "LocalEndPoint";

	@Override
	public void process(Exchange exchange) throws Exception {

		String message;
		FileTransferVO ftpRequestVO = exchange.getIn().getBody(FileTransferVO.class);
		if (ftpRequestVO == null) {
			message = MessageUtil.getMessage("INVALID_FTP_REQUEST");
			throw new IllegalArgumentException(message);
		}

		if (ftpRequestVO.getAction() == null) {
			message = MessageUtil.getMessage("INVALID_ACTION");
			throw new IllegalArgumentException(message);
		}

		if (ftpRequestVO.getProtocol() == null) {
			message = MessageUtil.getMessage("INVALID_PROTOCOL");
			throw new IllegalArgumentException(message);
		}

		if (ftpRequestVO.getPort() == null || ftpRequestVO.getPort() < 1 || ftpRequestVO.getPort() > 65535) {
			message = MessageUtil.getMessage("INVALID_SERVER_PORT");
			throw new IllegalArgumentException(message);
		}
		AppBaseExceptionLogger.printInfoMessage("Action", ftpRequestVO.getAction());
		AppBaseExceptionLogger.printInfoMessage("Protocol", ftpRequestVO.getProtocol());
		AppBaseExceptionLogger.printInfoMessage("Port", ftpRequestVO.getPort());

		String hostName = FtpServiceUtil.requiredField(ftpRequestVO.getServerId(), "INVALID_SERVER_ID");
		if (!hostName.matches("(?i)^[a-z0-9](?:[a-z0-9.-]*[a-z0-9])?$")) {
			throw new IllegalArgumentException("INVALID_SERVER_ID");
		}
		String userName = FtpServiceUtil.requiredField(ftpRequestVO.getUserName(), "INVALID_USERNAME");
		String password = FtpServiceUtil.requiredField(ftpRequestVO.getPassword(), "INVALID_PASSWORD");
		AppBaseExceptionLogger.printInfoMessage("ServerId", hostName);
		AppBaseExceptionLogger.printInfoMessage("UserName", userName);

		String remoteEndpoint = FtpServiceUtil.buildRemoteEndPoint(ftpRequestVO);
		exchange.getIn().setHeader(TRANSFER_ACTION_HEADER, ftpRequestVO.getAction().name().toLowerCase());
		if(FtpActionEnum.UPLOAD == ftpRequestVO.getAction()) {
			exchange.getIn().setBody(FtpServiceUtil.filesToUpload(Path.of(ftpRequestVO.getSourceDirectoryPath()), ftpRequestVO.getFileName()));
		} else {
			exchange.getIn().setHeader(LOCAL_END_POINT,
					FtpServiceUtil.buildLocalDownloadEndPoint(ftpRequestVO.getDestinationDirectoryPath()));
			exchange.getIn().setHeader(Exchange.FILE_NAME, ftpRequestVO.getFileName());
		}
		exchange.getIn().setHeader(TRANSFER_END_POINT, remoteEndpoint);
		return;
	}
}