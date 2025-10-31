package com.tangazoletu.spotcashPortalEngine.dto;

import lombok.Builder;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.Arrays;
@Data
@Builder
public class CreateFileRequest {

    private MultipartFile[] files;

    private BigDecimal orgId;

}
