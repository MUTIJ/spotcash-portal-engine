package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import javax.xml.bind.annotation.XmlRootElement;
import java.util.Date;

@Entity
@Table(name = "SP_CONN_ERRORS")
@XmlRootElement
public class SpConnError {
    @Id
    @Column(name = "ID", nullable = false)
    @GeneratedValue(strategy=GenerationType.AUTO
            ,generator = "SP_CONN_ERRORS_SEQ")
    @SequenceGenerator(name = "SP_CONN_ERRORS_SEQ", sequenceName = "SP_CONN_ERRORS_SEQ", allocationSize = 1)
    private Long id;

    @Column(name = "CLIENT_ID", nullable = false)
    private Long clientId;

    @Column(name = "ERROR_TYPE", nullable = false, length = 100)
    private String errorType;

    @Column(name = "TRX_TYPE", nullable = false, length = 100)
    private String trxType;

    @Column(name = "ERROR_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date errorTime;

    public Date getErrorTime() {
        return errorTime;
    }

    public void setErrorTime(Date errorTime) {
        this.errorTime = errorTime;
    }

    public String getTrxType() {
        return trxType;
    }

    public void setTrxType(String trxType) {
        this.trxType = trxType;
    }

    public String getErrorType() {
        return errorType;
    }

    public void setErrorType(String errorType) {
        this.errorType = errorType;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
