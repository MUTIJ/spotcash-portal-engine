package com.tangazoletu.spotcashPortalEngine.entity;

import lombok.*;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

@Entity
@Table(name = "SP_MPESA_RECORDS")
@Data
@EqualsAndHashCode
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SpMpesaRecords{
    @Id
    @NotNull
    @Column(name = "ID")
    private BigDecimal id;
    
    @Column(name = "RECEIPT")
    private String receipt;

    @Column(name = "DATE_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateTime;
    
    @Column(name = "DETAILS")
    private String details;
    
    @Column(name = "STATUS")
    private String status;
    
    @Column(name = "WITHDRAWN")
    private String withdrawn;
    
    @Column(name = "PAID_ID")
    private String paidId;
    
    @Column(name = "BALANCE")
    private String balance;
    
    @Column(name = "TRANSACTION_TYPE")
    private String transactionType;
    
    @Column(name = "PHONE_NO")
    private String phoneNo;
    
    @Column(name = "OTHER_INFO")
    private String otherInfo;
    
    @Column(name = "BALANCE_CONFIRMED")
    private String balanceConfirmed;
    
    @Column(name = "TRANSACTION_PARTY_DETAILS")
    private String transactionPartyDetails;
    
    @Column(name = "BUSINESS_NUMBER")
    private String businessNumber;

    @Column(name = "CLIENT_ID")
    private BigInteger clientId;

    @Column(name = "ORIGINAL_PHONE_NO")
    
    private String originalPhoneNo;
    
    @Column(name = "EDIT_REASON")
    private String editReason;

    @Column(name = "COMMENTS")
    private String comments;
    
    @Column(name = "EDITTED_BY")
    private BigInteger edittedBy;

}
