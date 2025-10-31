package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

@Entity
    @Table(name = "SP_LOYALTY_POINTS_CONFIGS")
    @XmlRootElement
    @NamedQueries({
            @NamedQuery(name = "SpLoyaltyPointsConfigs.findAll", query = "SELECT s FROM SpLoyaltyPointsConfigs s")
    })
    public class SpLoyaltyPointsConfigs {
        @Id
        @Basic(optional = false)
        @NotNull
        @Column(name = "ID")
        private BigDecimal id;
        @Column(name = "CLIENT_ID")
        private BigDecimal clientId;
        @Size(max = 255)
        @Column(name = "CLIENT_USERNAME")
        private String clientUsername;
        @Size(max = 255)
        @Column(name = "CLIENT_SECRET")
        private String clientSecret;
        @Column(name = "STATUS")
        private BigDecimal status;
        @Size(max = 255)
        @Column(name = "BASE_URL")
        private String baseUrl;
        @Size(max = 255)
        @Column(name = "INTRASH")
        private String inTrash;

        @Basic
        @Column(name = "DATE_CREATED")
        @Temporal(TemporalType.TIMESTAMP)
        private Date dateCreated;
        @Size(max = 255)
        @Column(name = "TOKEN")
        private String token;

        @Column(name = "TOKEN_REFRESH_TIME")
        @Temporal(TemporalType.TIMESTAMP)
        private Date tokenRefreshTime;

        @Column(name = "TOKEN_DURATION_TIME")
        private BigInteger tokenDurationTime;

        public SpLoyaltyPointsConfigs() {
        }

        public BigDecimal getId() {
            return id;
        }

        public void setId(BigDecimal id) {
            this.id = id;
        }

        public BigDecimal getClientId() {
            return clientId;
        }

        public void setClientId(BigDecimal clientId) {
            this.clientId = clientId;
        }

        public String getClientUsername() {
            return clientUsername;
        }

        public void setClientUsername(String clientUsername) {
            this.clientUsername = clientUsername;
        }

        public String getClientSecret() {
            return clientSecret;
        }

        public void setClientSecret(String clientSecret) {
            this.clientSecret = clientSecret;
        }

        public BigDecimal getStatus() {
            return status;
        }

        public void setStatus(BigDecimal status) {
            this.status = status;
        }

        public String getBaseUrl() {
            return baseUrl;
        }

        public void setBaseUrl(String baseUrl) {
            this.baseUrl = baseUrl;
        }

        public String getInTrash() {
            return inTrash;
        }

        public void setInTrash(String inTrash) {
            this.inTrash = inTrash;
        }

        public Date getDateCreated() {
            return dateCreated;
        }

        public void setDateCreated(Date dateCreated) {
            this.dateCreated = dateCreated;
        }

        public String getToken() {return token;}

        public void setToken(String token) {this.token = token;}

        public Date getTokenRefreshTime() {return tokenRefreshTime;}

        public void setTokenRefreshTime(Date tokenRefreshTime) {this.tokenRefreshTime = tokenRefreshTime;}

        public BigInteger getTokenDurationTime() {return tokenDurationTime;}

        public void setTokenDurationTime(BigInteger tokenDurationTime) {this.tokenDurationTime = tokenDurationTime;}

        @Override
        public String toString() {
            return "SpLoyaltyPointsConfigs{" +
                    "id=" + id +
                    ", clientId=" + clientId +
                    ", clientUsername='" + clientUsername + '\'' +
                    ", clientSecret='" + clientSecret + '\'' +
                    ", status=" + status +
                    ", baseUrl='" + baseUrl + '\'' +
                    ", inTrash='" + inTrash + '\'' +
                    ", token='" + token + '\'' +
                    ", tokenDurationTime=" + tokenDurationTime +
                    '}';
        }
    }
