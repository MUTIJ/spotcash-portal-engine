package com.tangazoletu.spotcashPortalEngine.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.math.BigDecimal;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class FileData {
    private BigDecimal id;
    private String name;
    private String path;
    private String previewPath;
    private String contentType;
    private String content;
    private String contentSize;
    private String description;
    private String type;
    private Integer parentFolderId;
    private Long timeCreated;
    private Long timeUpdated;
}
