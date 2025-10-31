package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.math.BigInteger;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.Date;

@Entity
@Table(name = "SP_IBEMAILALERT")
@XmlRootElement
    @NamedQueries({
          @NamedQuery(name = "SpIbemailalert.findAll", query = "SELECT e FROM SpIbemailalert e")
        , @NamedQuery(name = "SpIbemailalert.findById", query = "SELECT e FROM SpIbemailalert e WHERE e.id = :id")
        , @NamedQuery(name = "SpIbemailalert.findByClientId", query = "SELECT e FROM SpIbemailalert e WHERE e.clientId = :clientId")
        , @NamedQuery(name = "SpIbemailalert.findByAlertMessage", query = "SELECT e FROM SpIbemailalert e WHERE e.alertMessage = :alertMessage")
        , @NamedQuery(name = "SpIbemailalert.findByEmailAddress", query = "SELECT e FROM SpIbemailalert e WHERE e.emailAddress = :emailAddress")
        , @NamedQuery(name = "SpIbemailalert.findByDateSent", query = "SELECT e FROM SpIbemailalert e WHERE e.dateSent = :dateSent")
        , @NamedQuery(name = "SpIbemailalert.findByEmailHeader", query = "SELECT e FROM SpIbemailalert e WHERE e.emailHeader = :emailHeader")
        , @NamedQuery(name = "SpIbemailalert.findBySubject", query = "SELECT e FROM SpIbemailalert e WHERE e.subject = :subject")
        , @NamedQuery(name = "SpIbemailalert.findByResetToken", query = "SELECT e FROM SpIbemailalert e WHERE e.resetToken = :resetToken")
        , @NamedQuery(name = "SpIbemailalert.findByIsTokenValid", query = "SELECT e FROM SpIbemailalert e WHERE e.isTokenValid = :isTokenValid")
        , @NamedQuery(name = "SpIbemailalert.findByUuid", query = "SELECT e FROM SpIbemailalert e WHERE e.uuid = :uuid")
        , @NamedQuery(name = "SpIbemailalert.findByTimeStamp", query = "SELECT e FROM SpIbemailalert e WHERE e.timeStamp = :timeStamp")
        , @NamedQuery(name = "SpIbemailalert.findByDateInitiated", query = "SELECT e FROM SpIbemailalert e WHERE e.dateInitiated = :dateInitiated")
        , @NamedQuery(name = "SpIbemailalert.findByDateValidated", query = "SELECT e FROM SpIbemailalert e WHERE e.dateValidated = :dateValidated")})
public class SpIbemailalert implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Column(name = "ID", nullable = false)
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "SP_IBEMAILALERT_SEQ")
    @SequenceGenerator(name = "SP_IBEMAILALERT_SEQ", sequenceName = "SP_IBEMAILALERT_SEQ",allocationSize = 1)
    private Long id;

    @Column(name = "CLIENT_ID")
    private BigInteger clientId;

    @Column(name = "ALERT_MESSAGE", length = 4000)
    private String alertMessage;

    @Column(name = "EMAIL_ADDRESS", length = 1000)
    private String emailAddress;

    @Column(name = "DATE_SENT")
    private Date dateSent;

    @Column(name = "EMAIL_HEADER", length = 1000)
    private String emailHeader;

    @Column(name = "SUBJECT", length = 1000)
    private String subject;

    @Column(name = "RESET_TOKEN", length = 100)
    private String resetToken;

    @Column(name = "IS_TOKEN_VALID")
    private int isTokenValid;

    @Column(name = "UUID", length = 100)
    private String uuid;

    @Column(name = "TIME_STAMP")
    private Timestamp timeStamp;

    @Column(name = "DATE_INITIATED")
    private Timestamp dateInitiated;

    @Column(name = "DATE_VALIDATED")
    private Instant dateValidated;

    @Column(name = "MSISDN", length = 100)
    private String msisdn;

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    @Transient
    private String userName;
    @Transient
    private String clientLogo;

    public String getClientLogo() {
        return clientLogo;
    }

    public void setClientLogo(String clientLogo) {
        this.clientLogo = clientLogo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigInteger getClientId() {
        return clientId;
    }

    public void setClientId(BigInteger clientId) {
        this.clientId = clientId;
    }

    public String getAlertMessage() {
        return alertMessage;
    }

    public void setAlertMessage(String alertMessage) {
        this.alertMessage = alertMessage;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public Date getDateSent() {
        return dateSent;
    }

    public void setDateSent(Date dateSent) {
        this.dateSent = dateSent;
    }

    public String getEmailHeader() {
        return emailHeader;
    }

    public void setEmailHeader(String emailHeader) {
        this.emailHeader = emailHeader;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getResetToken() {
        return resetToken;
    }

    public void setResetToken(String resetToken) {
        this.resetToken = resetToken;
    }

    public int getIsTokenValid() {
        return isTokenValid;
    }

    public void setIsTokenValid(int isTokenValid) {
        this.isTokenValid = isTokenValid;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public Timestamp getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(Timestamp timeStamp) {
        this.timeStamp = timeStamp;
    }

    public Timestamp getDateInitiated() {
        return dateInitiated;
    }

    public void setDateInitiated(Timestamp dateInitiated) {
        this.dateInitiated = dateInitiated;
    }

    public Instant getDateValidated() {
        return dateValidated;
    }

    public void setDateValidated(Instant dateValidated) {
        this.dateValidated = dateValidated;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

}