package com.tangazoletu.spotcashPortalEngine.entity;

import java.math.BigDecimal;
import java.math.BigInteger;

public class CustomerServiceConfigs {
    String service_id;
    BigDecimal min_amount;
    BigDecimal max_amount;
    BigInteger max_daily;

    public String getService_id() {
        return service_id;
    }

    public void setService_id(String service_id) {
        this.service_id = service_id;
    }

    public BigDecimal getMin_amount() {
        return min_amount;
    }

    public void setMin_amount(BigDecimal min_amount) {
        this.min_amount = min_amount;
    }

    public BigDecimal getMax_amount() {
        return max_amount;
    }

    public void setMax_amount(BigDecimal max_amount) {
        this.max_amount = max_amount;
    }

    public BigInteger getMax_daily() {
        return max_daily;
    }

    public void setMax_daily(BigInteger max_daily) {
        this.max_daily = max_daily;
    }
}
