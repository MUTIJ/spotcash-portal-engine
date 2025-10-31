package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import java.math.BigInteger;
import java.util.Objects;

//Entity of table that will contain hashed representations of phone numbers
@Entity
@Table(name = "SP_GLOBAL_HASHED_MSISDN")
public class SpGlobalHashedMsisdn {
    @Basic
    @Column(name = "ID")
    @Id
    private BigInteger id;
    @Basic
    @Column(name = "MSISDN")
    private String msisdn;
    @Basic
    @Column(name = "HASHED_MSISDN")
    private String hashedMsisdn;

    public BigInteger getId() {
        return id;
    }

    public void setId(BigInteger id) {
        this.id = id;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public String getHashedMsisdn() {
        return hashedMsisdn;
    }

    public void setHashedMsisdn(String hashedMsisdn) {
        this.hashedMsisdn = hashedMsisdn;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SpGlobalHashedMsisdn that = (SpGlobalHashedMsisdn) o;
        return Objects.equals(id, that.id) && Objects.equals(msisdn, that.msisdn) && Objects.equals(hashedMsisdn, that.hashedMsisdn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, msisdn, hashedMsisdn);
    }
}