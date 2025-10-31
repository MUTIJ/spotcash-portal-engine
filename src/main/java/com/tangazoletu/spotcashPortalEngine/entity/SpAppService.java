package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigInteger;
import lombok.Data;

@Entity
@Table(name = "SP_APP_SERVICE")
@Data
public class SpAppService implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private BigInteger id;

    @Column(name = "CLIENT_ID")
    private BigInteger clientId;

    @Column(name = "SERVICE_NAME")
    private String serviceName;

    @Column(name = "SERVICE_DESCRIPTION")
    private String serviceDescription;

    @Column(name = "SERVICE_JOURNEY")
    @Lob
    private String serviceJourney;

    @Column(name = "STATUS")
    private Integer status;

    @Column(name = "ENDPOINT")
    private String endpoint;

    @Column(name = "CREATED_BY")
    private String createdBy;

    @Column(name = "SERVICE_CODE")
    private String serviceCode;

    @Column(name = "IN_TRASH")
    private String inTrash;

    @Column(name = "INITIALS")
    private String initials;

    @Column(name = "SERVICE_ICON")
    private String serviceIcon;

    @Column(name = "CATEGORY")
    private String category;

    @Column(name = "POSITION")
    private String position;

    @Column(name = "CHILD_OF")
    private String childOf;

    @Column(name = "REQUIRES_HEADER")
    private BigInteger requiresHeader;

    @Column(name = "MESSAGE_TEMPLATE")
    private String messageTemplate;

    @Column(name = "USE_RECEIPT")
    private BigInteger useReceipt;

    @Column(name = "LOOPING_CONSTRAINTS")
    @Lob
    private String loopingConstraints;

    @Column(name = "IMSI_CHECK")
    private String imsiCheck;

    @Column(name = "APP_AUTHENTICATION")
    private String appAuthentication;

    @Column(name = "TRX_SERVICE_ID")
    private BigInteger trxServiceId;

    @Column(name = "SUCCESS_MESSAGE_TEMPLATE")
    private String successMessageTemplate;

}

