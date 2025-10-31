package com.tangazoletu.spotcashPortalEngine.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UploadedFileDetails {
    private String fileName;
    private String fileType;
    private long fileSize;
    private String mimeType;
    private String base64String;
}
