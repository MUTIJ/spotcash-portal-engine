/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

/**
 *
 * @author evans.kimeli
 */
@Entity
@Table(name = "SP_ORG_LOAN_SETTINGS")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "SpOrgLoanSettings.findAll", query = "SELECT s FROM SpOrgLoanSettings s")
    , @NamedQuery(name = "SpOrgLoanSettings.findById", query = "SELECT s FROM SpOrgLoanSettings s WHERE s.id = :id")
    , @NamedQuery(name = "SpOrgLoanSettings.findByClientId", query = "SELECT s FROM SpOrgLoanSettings s WHERE s.clientId = :clientId")
    , @NamedQuery(name = "SpOrgLoanSettings.findByParamName", query = "SELECT s FROM SpOrgLoanSettings s WHERE s.paramName = :paramName")
    , @NamedQuery(name = "SpOrgLoanSettings.findByParamValue", query = "SELECT s FROM SpOrgLoanSettings s WHERE s.paramValue = :paramValue")})
public class SpOrgLoanSettings implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID")
    private BigDecimal id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "CLIENT_ID")
    private BigInteger clientId;
    @Size(max = 200)
    @Column(name = "PARAM_NAME")
    private String paramName;
    @Size(max = 200)
    @Column(name = "PARAM_VALUE")
    private String paramValue;

    public SpOrgLoanSettings() {
    }

    public SpOrgLoanSettings(BigDecimal id) {
        this.id = id;
    }

    public SpOrgLoanSettings(BigDecimal id, BigInteger clientId) {
        this.id = id;
        this.clientId = clientId;
    }

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public BigInteger getClientId() {
        return clientId;
    }

    public void setClientId(BigInteger clientId) {
        this.clientId = clientId;
    }

    public String getParamName() {
        return paramName;
    }

    public void setParamName(String paramName) {
        this.paramName = paramName;
    }

    public String getParamValue() {
        return paramValue;
    }

    public void setParamValue(String paramValue) {
        this.paramValue = paramValue;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof SpOrgLoanSettings)) {
            return false;
        }
        SpOrgLoanSettings other = (SpOrgLoanSettings) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.tangazoletu.newspotcashrestapi.entity.SpOrgLoanSettings[ id=" + id + " ]";
    }
    
}
