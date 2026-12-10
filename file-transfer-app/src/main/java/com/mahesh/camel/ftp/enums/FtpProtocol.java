package com.mahesh.camel.ftp.enums;

public enum FtpProtocol {

    FTP(1, "FTP"),
    SFTP(2, "SFTP");

    private final int code;
    private final String description;

    FtpProtocol(int code, String description) {
        this.code = code;
        this.description = description;
    }

    public int getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }
}