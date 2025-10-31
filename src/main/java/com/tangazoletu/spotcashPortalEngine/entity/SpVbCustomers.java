package com.tangazoletu.spotcashPortalEngine.entity;


import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.math.BigDecimal;

@Entity
@Table(name = "SP_VB_CUSTOMERS")
@XmlRootElement
@NamedQueries({
        @NamedQuery(name = "SpVbCustomers.findAll", query = "SELECT s FROM SpVbCustomers s"),
        @NamedQuery(name = "SpVbCustomers.findByMsisdn", query = "SELECT s FROM SpVbCustomers s WHERE s.msisdn = :msisdn"),
        @NamedQuery(name = "SpVbCustomers.findByClient_id", query = "SELECT s FROM SpVbCustomers s WHERE s.client_id = :client_id"),
        @NamedQuery(name = "SpVbCustomers.findByRegStatus", query = "SELECT s FROM SpVbCustomers s WHERE s.status = :status"),
        @NamedQuery(name = "SpVbCustomers.findByRefferedBy", query = "SELECT s FROM SpVbCustomers s WHERE s.referee = :referee")
//        @NamedQuery(name = "SpVbCustomers.findByMsisdn", query = "SELECT s FROM SpVbCustomers s WHERE s.msisdn = :msisdn"),
//        @NamedQuery(name = "SpVbCustomers.findByMsisdn", query = "SELECT s FROM SpVbCustomers s WHERE s.msisdn = :msisdn")
})
public class SpVbCustomers implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "SEQ_SP_VB_CUSTOMERS_TABLE")
    @SequenceGenerator(name = "SEQ_SP_VB_CUSTOMERS_TABLE", sequenceName = "SEQ_SP_VB_CUSTOMERS_TABLE",allocationSize = 1)
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID")
    private BigDecimal id;
    @Column(name = "MSISDN")
    private String msisdn;

    public SpVbCustomers() {
    }


    @Column(name = "ORG_ID")
    private String client_id;

    @Column(name = "REG_PROCESSING_STATUS")
    private String status;

    @Column(name = "REFERRED_BY")
    private String referee;

    public String getClient_id() {
        return client_id;
    }

    public void setClient_id(String client_id) {
        this.client_id = client_id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReferee() {
        return referee;
    }

    public void setReferee(String referee) {
        this.referee = referee;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }
}
