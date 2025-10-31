package com.tangazoletu.spotcashPortalEngine.entity;

import lombok.*;

import javax.persistence.*;
import javax.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Date;

@Entity
@Table(name = "SP_REPORTS_CONFIG")
@Data
@EqualsAndHashCode
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SpReportsConfig {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SP_REPORTS_CONFIG_SEQ")
    @SequenceGenerator(name = "SP_REPORTS_CONFIG_SEQ", sequenceName = "SP_REPORTS_CONFIG_SEQ", allocationSize = 1)
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "CLIENT_ID")
    private Long clientId;

    @Column(name = "DURATION_PERIOD")
    private Long durationPeriod;

    @Column(name = "REPORT_SCHEDULE")
    private Long reportSchedule;

    @Column(name = "LAST_REPORT_TIME")
    private Instant lastReportTime;

    @Column(name = "DATE_CREATED")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateCreated;

    @Column(name = "STATUS")
    private Long status;

    @Column(name = "REPORT_TYPE")
    private Long reportType;

    @Size(max = 255)
    @Column(name = "REPORT_NAME")
    private String reportName;

    @Lob
    @Column(name = "REPORT_FIELDS")
    private String reportFields;

    @Column(name = "RECIEPIENT_TYPE")
    private Long reciepientType;

    @Size(max = 2000)
    @Column(name = "REPORT_RECIEPIENTS", length = 2000)
    private String reportReciepients;

    @Column(name = "LAST_UPDATED")
    @Temporal(TemporalType.TIMESTAMP)
    private Date lastUpdated;

    @Size(max = 20)
    @Column(name = "UPDATED_BY", length = 20)
    private String updatedBy;

    @Column(name = "REPORT_CONFIG_ID")
    private Long reportConfigId;

    @Size(max = 20)
    @Column(name = "INTRASH", length = 20)
    private String intrash;

}