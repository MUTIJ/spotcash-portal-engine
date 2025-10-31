package com.tangazoletu.spotcashPortalEngine.entity;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigInteger;
import java.sql.Timestamp;

@Entity
@Table(name = "SP_AUDIT_TRAIL")
@Data
public class SpAuditTrail implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private BigInteger id;

    @Column(name = "TYPE")
    private String type;

    @Column(name = "USER_ID")
    private BigInteger userId;

    @Column(name = "DESCRIPTION")
    private String description;

    @Column(name = "HOST_IP")
    private String hostIp;

    @Column(name = "LOG_DATE")
    private Timestamp logDate;

    @Column(name = "TRX_ID")
    private String trxId;

}
