package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @author njagi
 * @Date 24/05/2023
 */
@Entity
@Table(name = "B2B_SERVICES")
@XmlRootElement
    @NamedQueries({
            @NamedQuery(name = "B2bServices.findAll", query = "SELECT s FROM B2bServices s"),
            @NamedQuery(name = "B2bServices.findById", query = "SELECT s FROM B2bServices s WHERE s.id = :id"),
            @NamedQuery(name = "B2bServices.findByName", query = "SELECT s FROM B2bServices s WHERE s.name = :name"),
            @NamedQuery(name = "B2bServices.findByCategory", query = "SELECT s FROM B2bServices s WHERE s.category = :category"),
            @NamedQuery(name = "SpAccountTypes.findByType", query = "SELECT s FROM B2bServices s WHERE s.type = :type"),
            @NamedQuery(name = "SpAccountTypes.findByStatus", query = "SELECT s FROM B2bServices s WHERE s.status = :status"),
            @NamedQuery(name = "SpAccountTypes.findByShortCode", query = "SELECT s FROM B2bServices s WHERE s.shortCode = :shortCode"),
            @NamedQuery(name = "SpAccountTypes.findByProviderId", query = "SELECT s FROM B2bServices s WHERE s.providerId = :providerId")})

public class B2bServices implements Serializable {
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "NAME")
    private String name;

    @Column(name = "TYPE")
    private String type;

    @Column(name = "CATEGORY")
    private String category;

    @Column(name = "SHORTCODE")
    private String shortCode;

    @Basic(optional = false)
    @NotNull
    @Column(name = "STATUS")
    private BigDecimal status;

    @Column(name = "PROVIDER_ID", nullable = true, length = 20)
    private String providerId;
    @Basic
    @Column(name = "INTRASH", nullable = false, length = 20)
    private String intrash;

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public BigDecimal getStatus() {
        return status;
    }

    public void setStatus(BigDecimal status) {
        this.status = status;
    }

    public String getShortCode() {
        return shortCode;
    }

    public void setShortCode(String shortCode) {
        this.shortCode = shortCode;
    }


    public String getProviderId() { return providerId;  }

    public void setProviderId(String providerId) {  this.providerId = providerId;  }

    public String getIntrash() {
        return intrash;
    }

    public void setIntrash(String intrash) {
        this.intrash = intrash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof B2bServices)) {
            return false;
        }
        B2bServices other = (B2bServices) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }
}
