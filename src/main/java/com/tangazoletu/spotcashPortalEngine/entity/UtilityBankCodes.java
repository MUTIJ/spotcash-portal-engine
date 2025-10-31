package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/**
 *
 * @author moha
 */
@Entity
@Table(name = "UTILITY_BANK_CODES")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "UtilityBankCodes.findAll", query = "SELECT u FROM UtilityBankCodes u"),
    @NamedQuery(name = "UtilityBankCodes.findById", query = "SELECT u FROM UtilityBankCodes u WHERE u.id = :id"),
    @NamedQuery(name = "UtilityBankCodes.findByBankName", query = "SELECT u FROM UtilityBankCodes u WHERE u.bankName = :bankName"),
    @NamedQuery(name = "UtilityBankCodes.findByIswCode", query = "SELECT u FROM UtilityBankCodes u WHERE u.iswCode = :iswCode"),
    @NamedQuery(name = "UtilityBankCodes.findByCreatedAt", query = "SELECT u FROM UtilityBankCodes u WHERE u.createdAt = :createdAt"),
    @NamedQuery(name = "UtilityBankCodes.findByUpdatedAt", query = "SELECT u FROM UtilityBankCodes u WHERE u.updatedAt = :updatedAt"),
    @NamedQuery(name = "UtilityBankCodes.findByCategory", query = "SELECT u FROM UtilityBankCodes u WHERE u.category = :category"),
    @NamedQuery(name = "UtilityBankCodes.findByStatus", query = "SELECT u FROM UtilityBankCodes u WHERE u.status = :status"),
    @NamedQuery(name = "UtilityBankCodes.findByCategoryandStatus", query = "SELECT u FROM UtilityBankCodes u WHERE u.category = :category AND u.status = :status")})
public class UtilityBankCodes implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID")
    private BigDecimal id;
    @Size(max = 100)
    @Column(name = "BANK_NAME")
    private String bankName;
    @Column(name = "ISW_CODE")
    private BigInteger iswCode;
    @Column(name = "CREATED_AT")
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt;
    @Column(name = "UPDATED_AT")
    @Temporal(TemporalType.TIMESTAMP)
    private Date updatedAt;
    @Size(max = 20)
    @Column(name = "CATEGORY")
    private String category;
    @Column(name = "STATUS")
    private BigInteger status;

    public UtilityBankCodes() {
    }

    public UtilityBankCodes(BigDecimal id) {
        this.id = id;
    }

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public BigInteger getIswCode() {
        return iswCode;
    }

    public void setIswCode(BigInteger iswCode) {
        this.iswCode = iswCode;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public BigInteger getStatus() {
        return status;
    }

    public void setStatus(BigInteger status) {
        this.status = status;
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
        if (!(object instanceof UtilityBankCodes)) {
            return false;
        }
        UtilityBankCodes other = (UtilityBankCodes) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.tl.spotcash.app.entity.UtilityBankCodes[ id=" + id + " ]";
    }
    
}
