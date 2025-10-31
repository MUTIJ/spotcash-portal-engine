package com.tangazoletu.spotcashPortalEngine.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiDto {
    @NotEmpty(message = "Invalid Request data!")
    private String payload; //Holds the encrypted jsonData
}
