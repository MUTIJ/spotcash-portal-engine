package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

@Entity
@Table(name = "SP_CAMPAIGNS_SUBSCRIPTIONS")
public class SpCampaignsSubscriptions implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Basic(optional = false)
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "SP_CAMPAIGNS_SUBSCRIPTIONS_SEQ")
    @SequenceGenerator(name = "SP_CAMPAIGNS_SUBSCRIPTIONS_SEQ", sequenceName = "SP_CAMPAIGNS_SUBSCRIPTIONS_SEQ", allocationSize = 1)
    private BigDecimal id;

    @Column(name = "CAMPAIGN_ID")
    private BigInteger campaignId;

    @Column(name = "CLIENT_ID")
    private BigInteger clientId;
    @Column(name = "CAMPAIGN_TITLE")
    private String campaignTitle;

    @Column(name = "DESCRIPTION")
    private String description;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "AMOUNT")
    private String amount;

    @Column(name = "DATE_CREATED")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateCreated;

    @Column(name = "START_DATE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date startDate;

    @Column(name = "END_DATE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date endDate;

    @Column(name = "CALCULATE_POINTS")
    private BigInteger calcPoints;

    @Column(name ="CREATED_BY")
    private String createdBy;

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public BigInteger getCampaignId() {
        return campaignId;
    }

    public void setCampaignId(BigInteger campaignId) {
        this.campaignId = campaignId;
    }

    public String getCampaignTitle() {
        return campaignTitle;
    }

    public void setCampaignTitle(String campaignTitle) {
        this.campaignTitle = campaignTitle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public Date getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(Date dateCreated) {
        this.dateCreated = dateCreated;
    }

    public BigInteger getClientId() {
        return clientId;
    }

    public void setClientId(BigInteger clientId) {
        this.clientId = clientId;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public BigInteger getCalcPoints() {
        return calcPoints;
    }

    public void setCalcPoints(BigInteger calcPoints) {
        this.calcPoints = calcPoints;
    }


}
