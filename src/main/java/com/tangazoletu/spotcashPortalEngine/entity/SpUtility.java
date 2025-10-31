/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/**
 *
 * @author yeghon
 */
@Entity
@Table(name = "SP_UTILITY")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "SpUtility.findAll", query = "SELECT s FROM SpUtility s"),
    @NamedQuery(name = "SpUtility.findById", query = "SELECT s FROM SpUtility s WHERE s.id = :id"),
    @NamedQuery(name = "SpUtility.findByBillerId", query = "SELECT s FROM SpUtility s WHERE s.billerId = :billerId"),
    @NamedQuery(name = "SpUtility.findByName", query = "SELECT s FROM SpUtility s WHERE s.name = :name"),
    @NamedQuery(name = "SpUtility.findByImage", query = "SELECT s FROM SpUtility s WHERE s.image = :image"),
    @NamedQuery(name = "SpUtility.findByRefreshStatus", query = "SELECT s FROM SpUtility s WHERE s.refreshStatus = :refreshStatus"),
    @NamedQuery(name = "SpUtility.findByStatus", query = "SELECT s FROM SpUtility s WHERE s.status = :status"),
    @NamedQuery(name = "SpUtility.findByServiceId", query = "SELECT s FROM SpUtility s WHERE s.serviceId = :serviceId"),
    @NamedQuery(name = "SpUtility.findByInTrash", query = "SELECT s FROM SpUtility s WHERE s.inTrash = :inTrash"),
    @NamedQuery(name = "SpUtility.findByShowInApp", query = "SELECT s FROM SpUtility s WHERE s.showInApp = :showInApp"),
    @NamedQuery(name = "SpUtility.updateStatus", query = "UPDATE SpUtility SET status = :status, date = :date WHERE billerId = :billerId")

})
public class SpUtility implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "SP_UTILITY_SEQ")
    @SequenceGenerator(name = "SP_UTILITY_SEQ", sequenceName = "SP_UTILITY_SEQ", allocationSize = 1)
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID")
    private BigDecimal id;
    @Column(name = "BILLER_ID")
    private String billerId;
    @Column(name = "BILLER_NAME")
    private String name;
    @Column(name = "LOGO")
    private String image;
    @Column(name = "REFRESH_STATUS")
    private BigDecimal refreshStatus;
    @Column(name = "STATUS")
    private BigDecimal status;
    @Column(name = "LAST_REFRESH_DATE")
    private Date date;
    @Column(name = "SERVICE_ID")
    private BigDecimal serviceId;
    @Column(name = "INTRASH")
    private String inTrash;
    @Column(name = "PAYMENT_MODE")
    private BigInteger paymentMode;
    @Column(name = "SHOW_IN_APP")
    private BigInteger showInApp;

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getBillerId() {
        return billerId;
    }

    public void setBillerId(String billerId) {
        this.billerId = billerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public BigDecimal getRefreshStatus() {
        return refreshStatus;
    }

    public void setRefreshStatus(BigDecimal refreshStatus) {
        this.refreshStatus = refreshStatus;
    }

    public BigDecimal getStatus() {
        return status;
    }

    public void setStatus(BigDecimal status) {
        this.status = status;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public BigDecimal getServiceId() {
        return serviceId;
    }

    public void setServiceId(BigDecimal serviceId) {
        this.serviceId = serviceId;
    }

    public String getInTrash() {
        return inTrash;
    }

    public void setInTrash(String inTrash) {
        this.inTrash = inTrash;
    }

    public BigInteger getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(BigInteger paymentMode) {
        this.paymentMode = paymentMode;
    }

    public BigInteger getShowInApp() {
        return showInApp;
    }

    public void setShowInApp(BigInteger showInApp) {
        this.showInApp = showInApp;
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
        if (!(object instanceof SpUtility)) {
            return false;
        }
        SpUtility other = (SpUtility) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.tl.spotcash.app.entity.SpUtility[ id=" + id + " ]";
    }
}
