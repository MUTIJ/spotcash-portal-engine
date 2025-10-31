package com.tangazoletu.spotcashPortalEngine.entity;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigInteger;
import java.sql.Timestamp;

@Data
@Entity
@Table(name = "DP_ROUTING_CALLBACKS_ARCH")
public class DpRoutingCallbacksArch implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "dpRoutingSeq")
    @SequenceGenerator(name = "dpRoutingSeq", sequenceName = "DP_ROUTING_SEQ", allocationSize = 1)
    @Column(name = "ID")
    private BigInteger id;

    @Column(name = "CALLBACK")
    private String callback;

    @Column(name = "STATUS")
    private BigInteger status;

    @Column(name = "DATE_ADDED")
    private Timestamp dateAdded;

    @Column(name = "DP_TRX_ID")
    private String dpTrxId;

    @Column(name = "SP_TRX_ID")
    private String spTrxId;

    @Column(name = "CALLBACK_RETRY_COUNT")
    private BigInteger callbackRetryCount;

    @Column(name = "LAST_RETRY_TIME")
    private Timestamp lastRetryTime;

    @Column(name = "MPESA_TRX_ID")
    private String mpesaTrxId;

    @Column(name = "CLIENT_ID")
    private BigInteger clientId;

    @Column(name = "FROM_VALIDATION_REQUESTS")
    private BigInteger fromValidationRequests;

    @Column(name = "IS_FROM_UPLOAD")
    private BigInteger isFromUpload;
}
