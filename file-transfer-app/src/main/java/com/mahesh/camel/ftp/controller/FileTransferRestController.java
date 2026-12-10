package com.mahesh.camel.ftp.controller;

import org.apache.camel.ProducerTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mahesh.camel.ftp.enums.FtpActionEnum;
import com.mahesh.camel.ftp.vo.FileTransferVO;
import com.mahesh.cf.customexeception.AppBaseExceptionLogger;
import com.mahesh.fna.app.vo.MasterDataVO;

@RequestMapping("/api/ftpRestService")
@RestController
public class FileTransferRestController {

	@Autowired
	private ProducerTemplate producerTemplate;

	/**
	 * Backward-compatible upload endpoint.
	 */
	@PostMapping(value = "/upload")
	public MasterDataVO uploadFile(@RequestBody FileTransferVO fileTransferVO) {
		fileTransferVO.setAction(FtpActionEnum.UPLOAD);
		return performFtpOperation(fileTransferVO);
	}

	/**
	 * Backward-compatible download endpoint.
	 */
	@PostMapping(value = "/download")
	public MasterDataVO downloadFile(@RequestBody FileTransferVO fileTransferVO) {
		fileTransferVO.setAction(FtpActionEnum.DOWNLOAD);
		return performFtpOperation(fileTransferVO);
	}

	/**
	 * Transfers files according to the requested action.
	 */
	private MasterDataVO performFtpOperation(FileTransferVO fileTransferVO) {
		AppBaseExceptionLogger.printInfoMessage("transferFile", fileTransferVO.getAction());
		MasterDataVO dataVO = new MasterDataVO();
		try {
			producerTemplate.requestBody("direct:fileTransferAction", fileTransferVO);
			dataVO.setMasterKey(null);
			dataVO.setMasterValue("Success");
		} catch (Exception exception) {
			Throwable rootCause = getRootCause(exception);
			dataVO.setMasterKey(exception.getClass().getSimpleName());
			dataVO.setMasterValue(rootCause.getMessage() != null
					? rootCause.getMessage()
					: rootCause.getClass().getSimpleName());
		}
		return dataVO;
	}

	private Throwable getRootCause(Throwable exception) {
		Throwable rootCause = exception;
		while (rootCause.getCause() != null && rootCause.getCause() != rootCause) {
			rootCause = rootCause.getCause();
		}
		return rootCause;
	}

}