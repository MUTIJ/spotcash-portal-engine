package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

/**
 * @author njagi
 * @Date 24/01/2023
 */
@Entity
@Table(name = "AUTO_READ_SMS")
@XmlRootElement
public class HashKey {
    @Id
    @Column(name = "ID")
    @NotNull
    private String id;

    @Column(name = "CLIENT_ID")
    private String clientId;

    @Column(name = "HASH_KEY")
    private String hashKey;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getHashKey() {
        return hashKey;
    }

    public void setHashKey(String hashKey) {
        this.hashKey = hashKey;
    }
}
