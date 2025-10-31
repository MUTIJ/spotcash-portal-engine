package com.tangazoletu.spotcashPortalEngine.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.math.BigInteger;

@Data
public class ServicesModel {
    private BigInteger serviceId;
    private BigDecimal minAmount;
    private BigDecimal maxAmount;
    private BigDecimal maxDaily;
    private Integer status;
}
