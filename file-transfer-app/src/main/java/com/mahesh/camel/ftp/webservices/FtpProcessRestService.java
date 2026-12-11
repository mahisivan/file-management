package com.mahesh.camel.ftp.webservices;

import org.apache.camel.ProducerTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mahesh.camel.ftp.enums.FtpActionEnum;
import com.mahesh.camel.ftp.util.MessageUtil;
import com.mahesh.camel.ftp.vo.FileTransferVO;
import com.mahesh.cf.customexeception.AppBaseExceptionLogger;
import com.mahesh.fna.app.vo.MasterDataVO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/ftpProcessRestServiceAPI")
@Tag(name="FtpProcessRest-API", description = "Service to perform FTP operations using FTP/SFTP protocols")
public class FtpProcessRestService {

	@Autowired
	private ProducerTemplate producerTemplate;

	/**
	 * Backward-compatible upload endpoint.
	 */
	@PostMapping(value = "/uploadFile",  consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	@Operation(description = "Service to peform file upload")
	public MasterDataVO uploadFile(@RequestBody FileTransferVO fileTransferVO) {
		fileTransferVO.setAction(FtpActionEnum.UPLOAD);
		return performFtpOperation(fileTransferVO);
	}

	/**
	 * Backward-compatible download endpoint.
	 */
	@PostMapping(value = "/downloadFile",  consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	@Operation(description = "Service to peform file download")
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
			producerTemplate.requestBody("direct:fileTransfer_Action", fileTransferVO);
			dataVO.setMasterKey(null);
			dataVO.setMasterValue("Success");
		} catch (Exception ex) {
			Throwable rootCause = MessageUtil.getRootCause(ex);
			dataVO.setMasterKey(ex.getClass().getSimpleName());
			dataVO.setMasterValue(rootCause.getMessage() != null
					? rootCause.getMessage()
					: rootCause.getClass().getSimpleName());
		}
		return dataVO;
	}
}