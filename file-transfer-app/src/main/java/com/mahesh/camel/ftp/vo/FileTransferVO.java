package com.mahesh.camel.ftp.vo;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.mahesh.camel.ftp.enums.FtpActionEnum;
import com.mahesh.camel.ftp.enums.FtpProtocol;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({ "serverId", "port", "protocol", "sourceDirectoryPath", "destinationDirectoryPath", "username", "password", "fileName" })
public class FileTransferVO implements Serializable {

	/**
	 * Attribute to hold serverId
	 */
	@JsonProperty("ServerId")
	private String serverId;

	/**
	 * Attribute to hold port
	 */
	@JsonProperty("Port")
	private Integer port;

	/**
	 * Attribute to hold protocol
	 */
	@JsonProperty("Protocol")
	@JsonAlias("protocol")
	private FtpProtocol protocol;

	/**
	 * Attribute to hold sourceDirectoryPath
	 */
	@JsonProperty("SourceDirectoryPath")
	private String sourceDirectoryPath;

	/**
	 * Attribute to hold destinationDirectoryPath
	 */
	@JsonProperty("DestinationDirectoryPath")
	private String destinationDirectoryPath;

	/**
	 * Attribute to hold username
	 */
	@JsonProperty("UserName")
	@JsonAlias("userName")
	private String userName;

	/**
	 * Attribute to hold password
	 */
	@JsonProperty("Password")
	@JsonAlias("password")
	private String password;

	/**
	 * Attribute to hold fileName
	 */
	@JsonProperty("FileName")
	@JsonAlias("fileName")
	private String fileName;

	/**
	 * Attribute to hold action
	 */
	@JsonIgnore
	private FtpActionEnum action;

	/**
	 * @return the serverId
	 */
	public String getServerId() {
		return serverId;
	}

	/**
	 * @param serverId the serverId to set
	 */
	public void setServerId(String serverId) {
		this.serverId = serverId;
	}

	/**
	 * @return the port
	 */
	public Integer getPort() {
		return port;
	}

	/**
	 * @param port the port to set
	 */
	public void setPort(Integer port) {
		this.port = port;
	}

	/**
	 * @return the protocol
	 */
	public FtpProtocol getProtocol() {
		return protocol;
	}

	/**
	 * @param protocol the protocol to set
	 */
	public void setProtocol(FtpProtocol protocol) {
		this.protocol = protocol;
	}

	/**
	 * @return the sourceDirectoryPath
	 */
	public String getSourceDirectoryPath() {
		return sourceDirectoryPath;
	}

	/**
	 * @param sourceDirectoryPath the sourceDirectoryPath to set
	 */
	public void setSourceDirectoryPath(String sourceDirectoryPath) {
		this.sourceDirectoryPath = sourceDirectoryPath;
	}

	/**
	 * @return the destinationDirectoryPath
	 */
	public String getDestinationDirectoryPath() {
		return destinationDirectoryPath;
	}

	/**
	 * @param destinationDirectoryPath the destinationDirectoryPath to set
	 */
	public void setDestinationDirectoryPath(String destinationDirectoryPath) {
		this.destinationDirectoryPath = destinationDirectoryPath;
	}

	/**
	 * @return the userName
	 */
	public String getUserName() {
		return userName;
	}

	/**
	 * @param userName the userName to set
	 */
	public void setUserName(String userName) {
		this.userName = userName;
	}

	/**
	 * @return the password
	 */
	public String getPassword() {
		return password;
	}

	/**
	 * @param password the password to set
	 */
	public void setPassword(String password) {
		this.password = password;
	}

	/**
	 * @return the fileName
	 */
	public String getFileName() {
		return fileName;
	}

	/**
	 * @param fileName the fileName to set
	 */
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	/**
	 * @return the action
	 */
	public FtpActionEnum getAction() {
		return action;
	}

	/**
	 * @param action the action to set
	 */
	public void setAction(FtpActionEnum action) {
		this.action = action;
	}

	@Override
	public String toString() {
		return "FileTransferVO [serverId=" + serverId + ", port=" + port + ", protocol=" + protocol
				+ ", sourceDirectoryPath=" + sourceDirectoryPath + ", destinationDirectoryPath="
				+ destinationDirectoryPath + ", userName=" + userName + ", fileName="
				+ fileName + ", action=" + action + "]";
	}
}