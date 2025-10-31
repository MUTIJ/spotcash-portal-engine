package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import java.math.BigInteger;
import java.util.Objects;

@Entity
@Table(name = "LOAN_APPRAISAL_REPORT")
public class LoanAppraisalReport {
    @Basic
    @Column(name = "ID")
    @Id
    private BigInteger id;
    @Basic
    @Column(name = "CLIENT_ID")
    private BigInteger clientId;
    @Basic
    @Column(name = "CLIENT_NAME")
    private String clientName;
    @Basic
    @Column(name = "PRODUCT_NAME")
    private String productName;
    @Basic
    @Column(name = "CHECK_CBS_APPRAISAL")
    private BigInteger checkCbsAppraisal;
    @Basic
    @Column(name = "PRODUCT_CODE")
    private String productCode;

    public BigInteger getId() {
        return id;
    }

    public void setId(BigInteger id) {
        this.id = id;
    }

    public BigInteger getClientId() {
        return clientId;
    }

    public void setClientId(BigInteger clientId) {
        this.clientId = clientId;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public BigInteger getCheckCbsAppraisal() {
        return checkCbsAppraisal;
    }

    public void setCheckCbsAppraisal(BigInteger checkCbsAppraisal) {
        this.checkCbsAppraisal = checkCbsAppraisal;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LoanAppraisalReport that = (LoanAppraisalReport) o;
        return Objects.equals(id, that.id) && Objects.equals(clientId, that.clientId) && Objects.equals(clientName, that.clientName) && Objects.equals(productName, that.productName) && Objects.equals(checkCbsAppraisal, that.checkCbsAppraisal) && Objects.equals(productCode, that.productCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, clientId, clientName, productName, checkCbsAppraisal, productCode);
    }
}
