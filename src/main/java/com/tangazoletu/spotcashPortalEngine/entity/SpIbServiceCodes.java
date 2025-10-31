package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import java.math.BigInteger;
import java.sql.Timestamp;
import java.util.Objects;

@Entity
@Table(name = "SP_IB_SERVICE_CODES")
public class SpIbServiceCodes {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SP_IB_SERVICE_CODES_SEQ")
    @SequenceGenerator(name = "SP_IB_SERVICE_CODES_SEQ", sequenceName = "SP_IB_SERVICE_CODES_SEQ", allocationSize = 1)
    @Column(name = "ID")
    private BigInteger id;
    @Basic
    @Column(name = "SERVICE_NAME")
    private String serviceName;
    @Basic
    @Column(name = "SP_SERVICE_CODE_MAP")
    private String spServiceCodeMap;
    @Basic
    @Column(name = "IB_SERVICE_CODE")
    private String ibServiceCode;
    @Basic
    @Column(name = "IN_TRASH")
    private String inTrash;
    @Basic
    @Column(name = "DATE_CREATED")
    private Timestamp dateCreated;
    @Basic
    @Column(name = "LAST_UPDATED")
    private Timestamp lastUpdated;
    @Basic
    @Column(name = "CREATED_BY")
    private String createdBy;

    public BigInteger getId() {
        return id;
    }

    public void setId(BigInteger id) {
        this.id = id;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getSpServiceCodeMap() {
        return spServiceCodeMap;
    }

    public void setSpServiceCodeMap(String spServiceCodeMap) {
        this.spServiceCodeMap = spServiceCodeMap;
    }

    public String getIbServiceCode() {
        return ibServiceCode;
    }

    public void setIbServiceCode(String ibServiceCode) {
        this.ibServiceCode = ibServiceCode;
    }

    public String getInTrash() {
        return inTrash;
    }

    public void setInTrash(String inTrash) {
        this.inTrash = inTrash;
    }

    public Timestamp getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(Timestamp dateCreated) {
        this.dateCreated = dateCreated;
    }

    public Timestamp getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(Timestamp lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SpIbServiceCodes that = (SpIbServiceCodes) o;
        return Objects.equals(id, that.id) && Objects.equals(serviceName, that.serviceName) && Objects.equals(spServiceCodeMap, that.spServiceCodeMap) && Objects.equals(ibServiceCode, that.ibServiceCode) && Objects.equals(inTrash, that.inTrash) && Objects.equals(dateCreated, that.dateCreated) && Objects.equals(lastUpdated, that.lastUpdated) && Objects.equals(createdBy, that.createdBy);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, serviceName, spServiceCodeMap, ibServiceCode, inTrash, dateCreated, lastUpdated, createdBy);
    }
}
