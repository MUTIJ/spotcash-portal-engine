package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

/**
 *
 * @author liam
 */
@Entity
@Table(name = "SP_API_USERS")
@XmlRootElement
@NamedQueries({
        @NamedQuery(name = "SpApiUsers.findAll", query = "SELECT s FROM SpApiUsers s"),
        @NamedQuery(name = "SpApiUsers.findById", query = "SELECT s FROM SpApiUsers s WHERE s.id = :id"),
        @NamedQuery(name = "SpApiUsers.findByUsername", query = "SELECT s FROM SpApiUsers s WHERE s.username = :username"),
        @NamedQuery(name = "SpApiUsers.findByFullName", query = "SELECT s FROM SpApiUsers s WHERE s.fullName = :fullName"),
        @NamedQuery(name = "SpApiUsers.findByIntrash", query = "SELECT s FROM SpApiUsers s WHERE s.intrash = :intrash"),
        @NamedQuery(name = "SpApiUsers.findByDateCreated", query = "SELECT s FROM SpApiUsers s WHERE s.dateCreated = :dateCreated"),
        @NamedQuery(name = "SpApiUsers.findByPassword", query = "SELECT s FROM SpApiUsers s WHERE s.password = :password"),
        @NamedQuery(name = "SpApiUsers.findByAccessChannelId", query = "SELECT s FROM SpApiUsers s WHERE s.accessChannelId = :accessChannelId")})
public class SpApiUsers implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SP_API_USERS_SEQ")
    @SequenceGenerator(name = "SP_API_USERS_SEQ", sequenceName = "SP_API_USERS_SEQ", allocationSize = 1)
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID")
    private BigInteger id;
    @Size(max = 255)
    @Column(name = "USERNAME")
    private String username;
    @Size(max = 255)
    @Column(name = "FULL_NAME")
    private String fullName;
    @Size(max = 255)
    @Column(name = "INTRASH")
    private String intrash;
    @Column(name = "DATE_CREATED")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateCreated;
    @Column(name = "PASSWORD")
    private String password;
    @Column(name = "ACCESS_CHANNEL_ID")
    private BigInteger accessChannelId;

    public SpApiUsers() {
    }

    public SpApiUsers(BigInteger id) {
        this.id = id;
    }

    public BigInteger getId() {
        return id;
    }

    public void setId(BigInteger id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getIntrash() {
        return intrash;
    }

    public void setIntrash(String intrash) {
        this.intrash = intrash;
    }

    public Date getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(Date dateCreated) {
        this.dateCreated = dateCreated;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public BigInteger getAccessChannelId() {
        return accessChannelId;
    }

    public void setAccessChannelId(BigInteger accessChannelId) {
        this.accessChannelId = accessChannelId;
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
        if (!(object instanceof SpApiUsers)) {
            return false;
        }
        SpApiUsers other = (SpApiUsers) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    public SpApiUsers(String username, String password, String fullname, BigInteger accessChannelId) {
        this.username = username;
        this.password = password;
        this.fullName = fullname;
        this.accessChannelId = accessChannelId;
    }

    @Override
    public String toString() {
        return "com.tl.spotcash.app.entity.SpApiUsers[ id=" + id + " ]";
    }

}