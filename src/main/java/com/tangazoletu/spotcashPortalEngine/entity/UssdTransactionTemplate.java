package com.tangazoletu.spotcashPortalEngine.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;
import java.math.BigInteger;

@Builder
@AllArgsConstructor
@Entity
@Table(name = "USSD_TRANSACTION_TEMPLATE")
@XmlRootElement
public class UssdTransactionTemplate {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "USSD_TRANSACTION_TEMPLATE_SEQ")
    @SequenceGenerator(name = "USSD_TRANSACTION_TEMPLATE_SEQ", sequenceName = "USSD_TRANSACTION_TEMPLATE_SEQ", allocationSize = 1)
    @NotNull
    @Column(name = "ID", nullable = false)
    private BigInteger id;

    @Column(name = "CLIENT_ID", nullable = false)
    private BigInteger clientId;

    @Column(name = "SERVICE_CODE", nullable = false)
    private String serviceCode;

    @Column(name = "TEMPLATE_NAME", nullable = false)
    private String templateName;

    @Column(name = "MESSAGE_TEMPLATE", nullable = false)
    private String messageTemplate;

    public UssdTransactionTemplate() {
        // Default constructor
    }

    // Getters and Setters
    public BigInteger getId() {
        return id;
    }

    public void setId(BigInteger id) {
        this.id = id;
    }

    public BigInteger getClientId() {
        return clientId;
    }

    public void setClientId(BigInteger clientId) {
        this.clientId = clientId;
    }

    public String getServiceCode() {
        return serviceCode;
    }

    public void setServiceCode(String serviceCode) {
        this.serviceCode = serviceCode;
    }

    public String getTemplateName() {
        return templateName;
    }

    public void setTemplateName(String templateName) {
        this.templateName = templateName;
    }

    public String getMessageTemplate() {
        return messageTemplate;
    }

    public void setMessageTemplate(String messageTemplate) {
        this.messageTemplate = messageTemplate;
    }

    @Override
    public String toString() {
        return "UssdTransactionTemplate{" +
                "id=" + id +
                ", clientId=" + clientId +
                ", serviceCode='" + serviceCode + '\'' +
                ", templateName='" + templateName + '\'' +
                ", messageTemplate='" + messageTemplate + '\'' +
                '}';
    }
}
