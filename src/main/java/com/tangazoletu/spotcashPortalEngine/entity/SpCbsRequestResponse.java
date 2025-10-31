package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import javax.xml.bind.annotation.XmlRootElement;
import java.util.Date;

@Entity
@Table(name = "SP_CBS_REQUEST_RESPONSE")
@XmlRootElement
public class SpCbsRequestResponse {
    @Id
    @Column(name = "ID", nullable = false)
    @GeneratedValue(strategy=GenerationType.AUTO
            ,generator = "SP_CBS_REQUEST_RESPONSE_SEQ")
    @SequenceGenerator(name = "SP_CBS_REQUEST_RESPONSE_SEQ", sequenceName = "SP_CBS_REQUEST_RESPONSE_SEQ", allocationSize = 1)
    private Long id;

    @Column(name = "CLIENT_ID")
    private Long clientId;

    @Column(name = "MSISDN")
    private String phoneNumber;

    @Column(name = "TRX_TYPE")
    private String trxType;

    @Column(name = "REQUEST_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date requestTime;

    @Column(name = "REQUEST")
    private String request;

    @Column(name = "RESPONSE")
    private String response;

    @Column(name = "TRX_ID")
    private String trxId;

    public String getTrxId() { return trxId; }

    public void setTrxId(String trxId) { this.trxId = trxId;}

    public String getPhoneNumber() { return phoneNumber; }

    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getRequest() { return request; }

    public void setRequest(String request) { this.request = request; }

    public String getResponse() { return response; }

    public void setResponse(String response) { this.response = response; }

    public Date getRequestTime() {
        return requestTime;
    }

    public void setRequestTime(Date requestTime) {
        this.requestTime = requestTime;
    }
    public String getTrxType() {
        return trxType;
    }

    public void setTrxType(String trxType) {
        this.trxType = trxType;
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

