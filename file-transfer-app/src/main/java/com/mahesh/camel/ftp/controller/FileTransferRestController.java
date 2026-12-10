package com.mahesh.camel.ftp.controller;

import org.apache.camel.ProducerTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mahesh.camel.ftp.vo.FileTransferVO;
import com.mahesh.cf.customexeception.AppBaseExceptionLogger;
import com.mahesh.fna.app.vo.MasterDataVO;

@RequestMapping("/api/ftpRestService")
@RestController
public class FileTransferRestController {

	@Autowired
	private ProducerTemplate producerTemplate;
	
	/**
	 * Transfers files according to the requested action.
	 */
	@PostMapping(value = "/transfer")
	public MasterDataVO transferFile(@RequestBody FileTransferVO fileTransferVO) {
		AppBaseExceptionLogger.printInfoMessage("transferFile", fileTransferVO.toString());
		producerTemplate.requestBody("direct:fileTransferAction", fileTransferVO);
		MasterDataVO dataVO = new MasterDataVO();
		dataVO.setMasterKey(null);
		dataVO.setMasterValue("Success");
		return dataVO;
	}

	/**
	 * Backward-compatible upload endpoint.
	 */
	@PostMapping(value = "/upload")
	public MasterDataVO uploadFile(@RequestBody FileTransferVO fileTransferVO) {
		fileTransferVO.setAction("upload");
		return transferFile(fileTransferVO);
	}

	/**
	 * Backward-compatible download endpoint.
	 */
	@PostMapping(value = "/download")
	public MasterDataVO downloadFile(@RequestBody FileTransferVO fileTransferVO) {
		fileTransferVO.setAction("download");
		return transferFile(fileTransferVO);
	}

}