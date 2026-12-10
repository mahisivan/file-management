package com.mahesh.camel.ftp.enums;

public enum FtpActionEnum {

    UPLOAD(1, "UPLOAD_FILE"),
    DOWNLOAD(2, "DOWNLOAD_FILE");

    private final int code;
    private final String description;

    FtpActionEnum(int code, String description) {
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