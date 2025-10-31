package com.tangazoletu.spotcashPortalEngine.entity;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigInteger;
import java.sql.Timestamp;

@Entity
@Table(name = "DP_ROUTING_CALLBACKS")
@Data
public class DpRoutingCallback implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private BigInteger id;

    @Column(name = "CALLBACK")
    private String callback;

    @Column(name = "STATUS")
    private Integer status;

    @Column(name = "DATE_ADDED")
    private Timestamp dateAdded;

    @Column(name = "DP_TRX_ID")
    private String dpTrxId;

    @Column(name = "SP_TRX_ID")
    private String spTrxId;

    @Column(name = "CALLBACK_RETRY_COUNT")
    private BigInteger  callbackRetryCount;

    @Column(name = "LAST_RETRY_TIME")
    private Timestamp lastRetryTime;

    @Column(name = "MPESA_TRX_ID")
    private String mpesaTrxId;

    @Column(name = "CLIENT_ID")
    private BigInteger clientId;

    @Column(name = "FROM_VALIDATION_REQUESTS")
    private BigInteger  fromValidationRequests;

    @Column(name = "IS_FROM_UPLOAD")
    private BigInteger  isFromUpload;

    @Column(name = "MSISDN")
    private String msisdn;

    @Column(name = "MPESA_REGISTERED_NAME")
    private String mpesaRegisteredName;
}
