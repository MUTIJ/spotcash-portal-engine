package com.tangazoletu.spotcashPortalEngine.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@AllArgsConstructor
public class QueryDto {
    private String query;
    private Map<String, Object> params;
}
