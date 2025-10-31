package com.tangazoletu.spotcashPortalEngine.entity;

import lombok.Data;
import javax.persistence.*;
import java.math.BigInteger;

@Data
@Entity
@Table(name = "SP_IB_RECEIPT_TEMPLATE")
public class SpIbReceiptTemplate {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SP_IB_RECEIPT_TEMPLATE_SEQ")
    @SequenceGenerator(name = "SP_IB_RECEIPT_TEMPLATE_SEQ", sequenceName = "SP_IB_RECEIPT_TEMPLATE_SEQ", allocationSize = 1)
    @Column(name = "ID", nullable = false)
    private BigInteger id;

    @Column(name = "CLIENT_ID")
    private BigInteger clientId;

    @Column(name = "SERVICE_ID")
    private String serviceId;

    @Column(name = "TEMPLATE_NAME")
    private String templateName;

    @Column(name = "STATUS")
    private String status;

    @Lob
    @Column(name = "TEMPLATE_MESSAGE")
    private String templateMessage;
}

