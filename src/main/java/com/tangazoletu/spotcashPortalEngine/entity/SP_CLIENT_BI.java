




package com.tangazoletu.spotcashPortalEngine.entity;
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */


import lombok.Data;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.security.Timestamp;

/**
 *
 * @author evans.kimeli
 */
@Entity
@Table(name = "SP_CLIENT_BI")
@XmlRootElement
@Data
@NamedQueries({
        @NamedQuery(name = "SP_CLIENT_BI.findAll", query = "SELECT s FROM SP_CLIENT_BI s")
        , @NamedQuery(name = "SP_CLIENT_BI.findById", query = "SELECT s FROM SP_CLIENT_BI s WHERE s.id = :id")
        , @NamedQuery(name = "SP_CLIENT_BI.findByClientId", query = "SELECT s FROM SP_CLIENT_BI s WHERE s.client_id = :client_id")
        , @NamedQuery(name = "SP_CLIENT_BI.findByIframe", query = "SELECT s FROM SP_CLIENT_BI s WHERE s.iframe = :iframe")
       , @NamedQuery(name = "SP_CLIENT_BI.findByStatus", query = "SELECT s FROM SP_CLIENT_BI s WHERE s.status = :status")
        , @NamedQuery(name = "SP_CLIENT_BI.findByCreatedAt", query = "SELECT s FROM SP_CLIENT_BI s WHERE s.createdAt = :createdAt")
})
public class SP_CLIENT_BI implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?) @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SP_CLIENT_BI")
    @SequenceGenerator(name = "SP_CLIENT_BI", sequenceName = "SP_CLIENT_BI", allocationSize = 1)
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID")
    private int id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "CLIENT_ID")
    private int client_id;
    @Basic(optional = false)
    @Lob
    @Column(name = "IFRAME")
    private String iframe;
    @Basic(optional = false)
    @Column(name = "STATUS")
    private int status;
    @Column(name = "CREATED_AT")
    private String createdAt;

    public SP_CLIENT_BI() {
    }

    public SP_CLIENT_BI(int id) {
        this.id = id;
    }

    public SP_CLIENT_BI(int id, int client_id, String iframe, int status, Timestamp createdAt) {
        this.id = id;
        this.client_id = client_id;
        this.iframe = iframe;
        this.status = status;
        this.createdAt = String.valueOf(createdAt);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getClientId() {
        return client_id;
    }

    public void setClientId(int client_id) {
        this.client_id = client_id;
    }

    public String getIframe() {
        return iframe;
    }

    public void setIframe(String iframe) {
        this.iframe = iframe;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = String.valueOf(createdAt);
    }


    @Override
    public String toString() {

         return "com.tangazoletu.newspotcashrestapi.entity.SPClientIbConfiguration[ id=" + id + " ]";
    }

}