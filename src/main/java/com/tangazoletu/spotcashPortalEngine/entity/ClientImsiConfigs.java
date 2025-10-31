package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;


@Entity
@Table(name = "CLIENT_IMSI_CONFIGS")
@XmlRootElement
@NamedQueries({
        @NamedQuery(name = "ClientImsiConfigs.findAll", query = "SELECT s FROM ClientImsiConfigs s"),
        @NamedQuery(name = "ClientImsiConfigs.findById", query = "SELECT s FROM ClientImsiConfigs s WHERE s.id = :id"),
        @NamedQuery(name = "ClientImsiConfigs.findByClientId", query = "SELECT s FROM ClientImsiConfigs s WHERE s.clientId = :clientId"),
        @NamedQuery(name = "ClientImsiConfigs.findByServiceId", query = "SELECT s FROM ClientImsiConfigs s WHERE s.serviceId = :serviceId"),
        @NamedQuery(name = "ClientImsiConfigs.findBySwapPeriod", query = "SELECT s FROM ClientImsiConfigs s WHERE s.swapPeriod = :swapPeriod"),


})
public class ClientImsiConfigs implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID")
    private BigDecimal id;
    @Column(name = "CLIENT_ID")
    private BigInteger clientId;
    @Size(max = 255)
    @Column(name = "SERVICE_ID")
    private BigInteger serviceId;
    @Size(max = 255)
    @Column(name = "SWAP_PERIOD")
    private Integer swapPeriod;

    public ClientImsiConfigs() {
    }

    public ClientImsiConfigs(BigDecimal id) {
        this.id = id;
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

    public BigInteger getServiceId() {
        return serviceId;
    }

    public void setServiceId(BigInteger serviceId) {
        this.serviceId = serviceId;
    }

    public Integer getSwapPeriod() {
        return swapPeriod;
    }

    public void setSwapPeriod(Integer swapPeriod) {this.swapPeriod = swapPeriod;
    }



}
