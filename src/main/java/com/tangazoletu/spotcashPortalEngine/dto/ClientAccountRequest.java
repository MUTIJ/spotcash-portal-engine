package com.tangazoletu.spotcashPortalEngine.dto;

import java.math.BigDecimal;
import java.math.BigInteger;

public class ClientAccountRequest {
    private String action;
    private String accounttype;
    private String accountname;
    private BigInteger status;
    private BigDecimal minamount;
    private BigDecimal maxamount;
    private BigInteger thirdpartyid;
    private BigDecimal clientid;
    private String isagent;
    private String isagentstore;
    private String cell;

    public String getCell() {
        return cell;
    }

    public void setCell(String cell) {
        this.cell = cell;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getAccounttype() {
        return accounttype;
    }

    public void setAccounttype(String accounttype) {
        this.accounttype = accounttype;
    }

    public String getAccountname() {
        return accountname;
    }

    public void setAccountname(String accountname) {
        this.accountname = accountname;
    }

    public BigInteger getStatus() {
        return status;
    }

    public void setStatus(BigInteger status) {
        this.status = status;
    }

    public BigDecimal getMinamount() {
        return minamount;
    }

    public void setMinamount(BigDecimal minamount) {
        this.minamount = minamount;
    }

    public BigDecimal getMaxamount() {
        return maxamount;
    }

    public void setMaxamount(BigDecimal maxamount) {
        this.maxamount = maxamount;
    }

    public BigInteger getThirdpartyid() {
        return thirdpartyid;
    }

    public void setThirdpartyid(BigInteger thirdpartyid) {
        this.thirdpartyid = thirdpartyid;
    }

    public BigDecimal getClientid() {
        return clientid;
    }

    public void setClientid(BigDecimal clientid) {
        this.clientid = clientid;
    }

    public String getIsagent() {
        return isagent;
    }

    public void setIsagent(String isagent) {
        this.isagent = isagent;
    }

    public String getIsagentstore() {
        return isagentstore;
    }

    public void setIsagentstore(String isagentstore) {
        this.isagentstore = isagentstore;
    }

    public String isAgent() {
        return this.isagent;
    }

    public String isAgentStore() {
        return isagentstore;
    }
}
