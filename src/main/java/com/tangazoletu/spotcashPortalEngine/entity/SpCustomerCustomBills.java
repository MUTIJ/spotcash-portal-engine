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
 * Created on Thursday, 3/5/20
 * By yeghon.
 * Copyright Tangazoletu ltd. 2020
 */

@Entity
@Table(name = "SP_CUSTOMER_CUSTOM_BILLS")
@XmlRootElement
@NamedQueries({
        @NamedQuery(name = "SpCustomerCustomBills.findAll", query = "SELECT s FROM SpCustomerCustomBills s"),
        @NamedQuery(name = "SpCustomerCustomBills.findById", query = "SELECT s FROM SpCustomerCustomBills s WHERE s.id = :id"),
        @NamedQuery(name = "SpCustomerCustomBills.findByCustomerId", query = "SELECT s FROM SpCustomerCustomBills s WHERE s.customerId = :customerId"),
        @NamedQuery(name = "SpCustomerCustomBills.findByBillerName", query = "SELECT s FROM SpCustomerCustomBills s WHERE s.billerName = :billerName"),
        @NamedQuery(name = "SpCustomerCustomBills.findByAccntNo", query = "SELECT s FROM SpCustomerCustomBills s WHERE s.accntNo = :accntNo"),
        @NamedQuery(name = "SpCustomerCustomBills.findByPblNo", query = "SELECT s FROM SpCustomerCustomBills s WHERE s.pblNo = :pblNo"),
        @NamedQuery(name = "SpCustomerCustomBills.findByDateCreated", query = "SELECT s FROM SpCustomerCustomBills s WHERE s.dateCreated = :dateCreated"),
        @NamedQuery(name = "SpCustomerCustomBills.findByServiceId", query = "SELECT s FROM SpCustomerCustomBills s WHERE s.serviceId = :serviceId"),
        @NamedQuery(name = "SpCustomerCustomBills.findByInTrash", query = "SELECT s FROM SpCustomerCustomBills s WHERE s.inTrash = :inTrash"),
        @NamedQuery(name = "SpCustomerCustomBills.findByDateUpdated", query = "SELECT s FROM SpCustomerCustomBills s WHERE s.dateUpdated = :dateUpdated"),
        @NamedQuery(name = "SpCustomerCustomBills.findByAmount", query = "SELECT s FROM SpCustomerCustomBills s WHERE s.amount = :amount"),        
        @NamedQuery(name = "SpCustomerCustomBills.findByBillerId", query = "SELECT s FROM SpCustomerCustomBills s WHERE s.billerId = :billerId"),        
        @NamedQuery(name = "SpCustomerCustomBills.deleteBill", query = "DELETE FROM SpCustomerCustomBills WHERE id = :id")
})
public class SpCustomerCustomBills implements Serializable {
    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "SP_CUSTOMER_CUSTOM_BILLS_SEQ")
    @SequenceGenerator(name = "SP_CUSTOMER_CUSTOM_BILLS_SEQ", sequenceName = "SP_CUSTOMER_CUSTOM_BILLS_SEQ", allocationSize = 1)
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID")
    private BigInteger id;
    @Column(name = "CUSTOMER_ID")
    private String customerId;
    @Column(name = "BILLER_NAME")
    private String billerName;
    @Column(name = "ACCOUNT_NUMBER")
    private String accntNo;
    @Column(name = "PAYBILL_NUMBER")
    private String pblNo;
    @Column(name = "DATE_CREATED")
    private Date dateCreated;
    @Column(name = "SERVICE_ID")
    private BigInteger serviceId;
    @Column(name = "INTRASH")
    private String inTrash;
    @Column(name = "DATE_UPDATED")
    private Date dateUpdated;
    @Column(name = "AMOUNT")
    private BigDecimal amount;
    @Column(name = "BILER_ID")
    private BigInteger billerId;

    public BigInteger getId() {
        return id;
    }

    public void setId(BigInteger id) {
        this.id = id;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getBillerName() {
        return billerName;
    }

    public void setBillerName(String billerName) {
        this.billerName = billerName;
    }

    public String getAccntNo() {
        return accntNo;
    }

    public void setAccntNo(String accntNo) {
        this.accntNo = accntNo;
    }

    public String getPblNo() {
        return pblNo;
    }

    public void setPblNo(String pblNo) {
        this.pblNo = pblNo;
    }

    public Date getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(Date dateCreated) {
        this.dateCreated = dateCreated;
    }

    public BigInteger getServiceId() {
        return serviceId;
    }

    public void setServiceId(BigInteger serviceId) {
        this.serviceId = serviceId;
    }

    public String getInTrash() {
        return inTrash;
    }

    public void setInTrash(String inTrash) {
        this.inTrash = inTrash;
    }

    public Date getDateUpdated() {
        return dateUpdated;
    }

    public void setDateUpdated(Date dateUpdated) {
        this.dateUpdated = dateUpdated;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigInteger getBillerId() {
        return billerId;
    }

    public void setBillerId(BigInteger billerId) {
        this.billerId = billerId;
    }
    
    /*

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SpCustomerCustomBills that = (SpCustomerCustomBills) o;
        return id.equals(that.id) &&
                Objects.equals(customerId, that.customerId) &&
                Objects.equals(billerName, that.billerName) &&
                Objects.equals(accntNo, that.accntNo) &&
                Objects.equals(pblNo, that.pblNo) &&
                Objects.equals(dateCreated, that.dateCreated) &&
                serviceId.equals(that.serviceId) &&
                Objects.equals(inTrash, that.inTrash) &&
                Objects.equals(dateUpdated, that.dateUpdated) &&
                Objects.equals(amount, that.amount);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, customerId, billerName, accntNo, pblNo, dateCreated, serviceId, inTrash, dateUpdated, amount);
    }

    @Override
    public String toString() {
        return "SpCustomerCustomBills{" +
                "id=" + id +
                ", customerId='" + customerId + '\'' +
                ", billerName='" + billerName + '\'' +
                ", accntNo='" + accntNo + '\'' +
                ", pblNo='" + pblNo + '\'' +
                ", dateCreated=" + dateCreated +
                ", serviceId=" + serviceId +
                ", inTrash='" + inTrash + '\'' +
                ", dateUpdated=" + dateUpdated +
                ", amount=" + amount +
                '}';
    }*/

    @Override
    public String toString() {
        return "SpCustomerCustomBills{" + "id=" + id + ", customerId=" + customerId + ", billerName=" + billerName + ", accntNo=" + accntNo + ", pblNo=" + pblNo + ", dateCreated=" + dateCreated + ", serviceId=" + serviceId + ", inTrash=" + inTrash + ", dateUpdated=" + dateUpdated + ", amount=" + amount + ", billerId=" + billerId + '}';
    }
    
}