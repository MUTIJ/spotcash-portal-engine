package com.tangazoletu.spotcashPortalEngine.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "SP_AGENTS_CHANGE_LOGS")
public class SpAgentsChangeLogs implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "SP_AGENTS_LOGS_SEQ")
    @SequenceGenerator(name = "SP_AGENTS_LOGS_SEQ", sequenceName = "SP_AGENTS_LOGS_SEQ", allocationSize = 1)
    @Column(name = "ID", nullable = false)
    private BigDecimal id;

    @Column(name = "AGENT_ID", nullable = false)
    private BigDecimal agentId;

    @Column(name = "CHANGED_BY", nullable = false, length = 100)
    private BigInteger changedBy;

    @Column(name = "TIME_CHANGED", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date timeChanged;

    @Column(name = "RECEIPT_CHANGES")
    private String receiptChanges;

    @Column(name = "OTHER_CHANGES")
    private String otherChanges;

    @Column(name = "CLIENT_ID", nullable = false)
    private BigInteger clientId;

    @Column(name = "AGENT_RECEIPT_CHANGE")
    private String agentReceiptChange;


}
