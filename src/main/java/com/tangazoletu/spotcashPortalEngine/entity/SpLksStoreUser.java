package com.tangazoletu.spotcashPortalEngine.entity;

import lombok.*;

import javax.persistence.*;
import javax.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Date;

@Entity
@Table(name = "SP_LKS_STORE_USERS")
@Data
@EqualsAndHashCode
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SpLksStoreUser {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SP_LKS_STORE_USERS_SEQ")
    @SequenceGenerator(name = "SP_LKS_STORE_USERS_SEQ", sequenceName = "SP_LKS_STORE_USERS_SEQ", allocationSize = 1)
    @Column(name = "ID", nullable = false)
    private BigDecimal id;

    @Size(max = 100)
    @Column(name = "MSISDN", length = 100)
    private String msisdn;

    @Size(max = 100)
    @Column(name = "NAME", length = 100)
    private String name;

    @Size(max = 50)
    @Column(name = "LS_ACCOUNT_NUMBER", length = 50)
    private String lsAccountNumber;

    @Column(name = "CLIENT_ID")
    private BigDecimal clientId;

    @Size(max = 20)
    @Column(name = "IN_TRASH", length = 20)
    private String inTrash;

    @Column(name = "CREATED_BY")
    private BigDecimal createdBy;

    @Column(name = "DATE_CREATED")
    private Date dateCreated;

    @Column(name = "RECEIPT_STATUS")
    private BigDecimal receiptStatus;

    @Column(name = "APPROVED_BY")
    private BigDecimal approvedBy;

    @Size(max = 100)
    @Column(name = "APPROVAL_STATUS", length = 100)
    private String approvalStatus;

    @Column(name = "STATUS")
    private BigDecimal status;

//    @Size(max = 255)
//    @Column(name = "PASSWORD")
//    private String password;
//
//    @Column(name = "IS_OWNER")
//    private BigDecimal isOwner;

}