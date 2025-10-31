package com.tangazoletu.spotcashPortalEngine.entity;

import lombok.Data;

import javax.persistence.*;
import java.math.BigInteger;
import java.sql.Clob;

@Data
@Entity
@Table(name = "SP_IB_SERVICE")
public class SPIBService {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "service_seq")
    @SequenceGenerator(name = "service_seq", sequenceName = "SP_IB_SERVICE_SEQ", allocationSize = 1)
    @Column(name = "ID", nullable = false)
    private BigInteger id;

    @Column(name = "CLIENT_ID", nullable = false)
    private BigInteger clientId;

    @Column(name = "SERVICE_NAME")
    private String serviceName;

    @Column(name = "SERVICE_DESCRIPTION")
    private String serviceDescription;

    @Lob
    @Column(name = "SERVICE_JOURNEY")
    private String serviceJourney;

    @Column(name = "STATUS")
    private BigInteger status;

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

    @Lob
    @Column(name = "LOOPING_CONSTRAINTS")
    private String loopingConstraints;

    @Column(name = "TRX_SERVICE_ID")
    private BigInteger trxServiceId;

}
