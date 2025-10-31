/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tangazoletu.spotcashPortalEngine.entity;


import javax.persistence.*;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author patrick
 */
@Entity
@Table(name = "SWITCH_LOGS")
public class SwitchLogs implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "SWITCH_LOGS_SEQ")
    @SequenceGenerator(name = "SWITCH_LOGS_SEQ", sequenceName = "SWITCH_LOGS_SEQ", allocationSize = 1)    
    @Column(name = "ID")
    private BigDecimal id;
    @Basic(optional = false)
    @Size(min = 1, max = 20)
    @Column(name = "MSISDN")
    private String msisdn;
    @Basic(optional = false)
    @Column(name = "DESCRIPTION")
    private String description;
    @Column(name = "SESSION_ID")
    private String sessionId;
    @Basic(optional = false)
    @Column(name = "TIME_CREATED")
    @Temporal(TemporalType.TIMESTAMP)
    private Date timeCreated;
    

    public SwitchLogs() {
    }

    public SwitchLogs(BigDecimal id) {
        this.id = id;
    }

    public SwitchLogs(BigDecimal id, String msisdn, String description, Date timeCreated) {
        this.id = id;
        this.msisdn = msisdn;
        this.description = description;
        this.timeCreated = timeCreated;
    }

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getTimeCreated() {
        return timeCreated;
    }

    public void setTimeCreated(Date timeCreated) {
        this.timeCreated = timeCreated;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof SwitchLogs)) {
            return false;
        }
        SwitchLogs other = (SwitchLogs) object;
        return (this.id != null || other.id == null) && (this.id == null || this.id.equals(other.id));
    }

   
    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }
    
}
