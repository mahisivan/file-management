package com.mahesh.camel.ftp.vo;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.mahesh.camel.ftp.enums.FtpProtocol;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({ "serverId", "port", "protocol", "sourceDirectoryPath", "destinationDirectoryPath", "action",
		"username", "password", "fileName" })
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
	 * Attribute to hold serverId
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
	 * Attribute to hold action
	 */
	@JsonProperty("Action")
	@JsonAlias("action")
	private String action;

	/**
	 * Attribute to hold username
	 */
	@JsonProperty("Username")
	@JsonAlias("username")
	private String username;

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
	 * @param port the protocol to set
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
	 * @return the action
	 */
	public String getAction() {
		return action;
	}

	/**
	 * @param action the action to set
	 */
	public void setAction(String action) {
		this.action = action;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	@Override
	public String toString() {
		return "FileTransferVO [serverId=" + serverId + ", port=" + port + ", protocol=" + protocol
				+ ", sourceDirectoryPath=" + sourceDirectoryPath + ", destinationDirectoryPath="
				+ destinationDirectoryPath + ", action=" + action + ", username=" + username + ", fileName="
				+ fileName + "]";
	}

}