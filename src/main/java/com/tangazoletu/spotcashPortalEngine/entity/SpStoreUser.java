package com.tangazoletu.spotcashPortalEngine.entity;

import lombok.Data;

import javax.persistence.*;
import java.math.BigInteger;
import java.sql.Timestamp;

@Data
@Entity
@Table(name = "SP_STORE_USERS")
public class SpStoreUser {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "store_user_seq_gen")
    @SequenceGenerator(name = "store_user_seq_gen", sequenceName = "SP_STORE_USERS_SEQ", allocationSize = 1)
    @Column(name = "STORE_USER_ID", nullable = false)
    private BigInteger storeUserId;

    @Column(name = "AGENT_STORE_ID")
    private BigInteger agentStoreId;

    @Column(name = "CONTACT_NAME")
    private String contactName;

    @Column(name = "CONTACT_MSISDN", nullable = false)
    private String contactMsisdn;

    @Column(name = "INTRASH")
    private String inTrash;

    @Column(name = "ACTIVE_STATUS")
    private BigInteger activeStatus;

    @Column(name = "PIN")
    private String pin;

    @Column(name = "PASSWORD")
    private String password;

    @Column(name = "DATE_CREATED")
    private Timestamp dateCreated;

    @Column(name = "CLIENT_ID")
    private BigInteger clientId;

    @Column(name = "AGENT_TYPE")
    private BigInteger agentType;

    @Column(name = "PIN_RETRIES")
    private BigInteger pinRetries;

    @Column(name = "DEACTIVATION_COUNT")
    private BigInteger deactivationCount;
}

