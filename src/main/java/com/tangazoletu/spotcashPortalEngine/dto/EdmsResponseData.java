package com.tangazoletu.spotcashPortalEngine.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EdmsResponseData {
    @JsonProperty("data")
    private FileData[] data;

    @JsonProperty("return_message")
    private String returnMessage;

    @JsonProperty("return_code")
    private String returnCode;
}

