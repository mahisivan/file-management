# File Transfer App

The File Transfer App is a Spring Boot application that uses Apache Camel to upload files to or download files from an FTP/SFTP server. It exposes backward-compatible REST endpoints that accept a JSON request and return a status response.

## Functionality

- Upload one file or all regular files from a local source directory to a remote FTP/SFTP directory.
- Download a file from a remote FTP/SFTP directory to a local destination directory.
- Support the `FTP` and `SFTP` protocols.
- Validate the protocol, server, port, credentials, file name, and directories before starting the transfer.
- Return `Success` for a completed request or an exception type and root-cause message when the request fails.
- Use Apache Camel routes to split and upload local files or poll and download a remote file.

## Technology

- Java 25
- Spring Boot 4.0.6
- Apache Camel 4.22.3
- Maven
- FTP/SFTP via Camel FTP

## Configuration

The application configuration is in [application.properties](src/main/resources/config/application.properties).

| Setting | Default |
| --- | --- |
| HTTP port | `8081` |
| Context path | `/file-transfer-app` |
| Application name | `file-transfer-app` |
| Camel log level | `INFO` |
| Log file | `application.log` |

The full application URL is:

```text
http://localhost:8081/file-transfer-app
```

## Build and Run

Build and package the application:

```powershell
mvn clean package
```

Run it with Maven:

```powershell
mvn spring-boot:run
```

Or run the generated JAR:

```powershell
java -jar target/file-transfer-app-1.0-SNAPSHOT.jar
```

The application also requires the custom dependencies declared in `pom.xml` to be available in the configured Maven repositories.

## REST API

Content type:

```text
Content-Type: application/json
```

### Upload files

Uploads a named file, or every regular file in `SourceDirectoryPath` when `FileName` is omitted.

```text
POST http://localhost:8081/file-transfer-app/api/ftpRestService/upload
```

Request body:

```json
{
  "ServerId": "192.168.220.38",
  "Port": 21,
  "Protocol": "FTP",
  "SourceDirectoryPath": "D:/FtpServer/Upload",
  "DestinationDirectoryPath": "/Downloads",
  "UserName": "mahesh",
  "Password": "karthika",
  "FileName": "Photo.png"
}
```

To upload all files from `SourceDirectoryPath`, omit `FileName`:

```json
{
  "ServerId": "ftp.example.com",
  "Port": 21,
  "Protocol": "FTP",
  "SourceDirectoryPath": "D:/FtpServer/Upload",
  "DestinationDirectoryPath": "/Downloads",
  "UserName": "user",
  "Password": "password"
}
```

### Download a file

Downloads `FileName` from `SourceDirectoryPath` on the remote server and writes it to `DestinationDirectoryPath` on the local machine.

```text
POST http://localhost:8081/file-transfer-app/api/ftpRestService/download
```

Request body:

```json
{
  "ServerId": "192.168.220.38",
  "Port": 21,
  "Protocol": "FTP",
  "SourceDirectoryPath": "/Downloads",
  "DestinationDirectoryPath": "D:/FtpServer/Download",
  "UserName": "mahesh",
  "Password": "karthika",
  "FileName": "Test.txt"
}
```

## Request Details

| Field | Required | Description |
| --- | --- | --- |
| `ServerId` | Yes | FTP/SFTP hostname or IP address. |
| `Port` | Yes | Server port; must be between `1` and `65535`. |
| `Protocol` | Yes | `FTP` or `SFTP`. |
| `SourceDirectoryPath` | Yes | Local directory for upload or remote directory for download. |
| `DestinationDirectoryPath` | Yes | Remote directory for upload or local directory for download. |
| `UserName` | Yes | Account name used to connect to the server. |
| `Password` | Yes | Account password used to connect to the server. |
| `FileName` | Upload: optional; download: required | File name only, without a directory path. Omit it on upload to transfer all regular files in the source directory. |

The JSON properties also accept their lowercase aliases for `protocol`, `userName`, `password`, and `fileName`.

## Response

The successful response is:

```json
{
  "masterKey": null,
  "masterValue": "Success"
}
```

Property names may vary by the serialized `MasterDataVO` implementation. On failure, the response identifies the exception in `masterKey` and contains the root-cause message in `masterValue`.

Example failure response:

```json
{
  "masterKey": "IllegalArgumentException",
  "masterValue": "File was not found on the FTP server"
}
```