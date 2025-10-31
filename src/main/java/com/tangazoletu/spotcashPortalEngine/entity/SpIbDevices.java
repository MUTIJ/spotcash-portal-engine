package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import java.math.BigInteger;
import java.sql.Timestamp;
import java.util.Date;

@Entity
@Table(name = "SP_IB_DEVICES")
public class SpIbDevices {

    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "SP_IB_DEVICES_SEQ")
    @SequenceGenerator(name = "SP_IB_DEVICES_SEQ", sequenceName = "SP_IB_DEVICES_SEQ",allocationSize = 1)
    private int id;
    @Basic
    @Column(name = "CLIENT_ID")
    private Integer clientId;
    @Basic
    @Column(name = "USER_ID")
    private BigInteger userId;
    @Basic
    @Column(name = "OS")
    private String os;
    @Basic
    @Column(name = "DEVICE_MAKE")
    private String deviceMake;
    @Basic
    @Column(name = "LOCATION")
    private String location;
    @Basic
    @Column(name = "FIRST_TIME_LOGIN")
    @Temporal(TemporalType.TIMESTAMP)
    private Date firstTimeLogin;
    @Basic
    @Column(name = "LAST_LOGIN")
    @Temporal(TemporalType.TIMESTAMP)
    private Date lastLogin;
    @Basic
    @Column(name = "IP_ADDRESS")
    private String ipAddress;
    @Basic
    @Column(name = "DATE_CREATED")
    private Timestamp dateCreated;
    @Basic
    @Column(name = "STATUS")
    private Integer status;
    @Basic
    @Column(name = "IN_TRASH")
    private String inTrash;
    @Basic
    @Column(name = "UUID")
    private String uuid;

    @Basic
    @Column(name = "BROWSER")
    private String browser;

    @Basic
    @Column(name = "IS_TRUSTED")
    private BigInteger isTrusted;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Integer getClientId() {
        return clientId;
    }

    public void setClientId(Integer clientId) {
        this.clientId = clientId;
    }

    public BigInteger getUserId() {
        return userId;
    }

    public void setUserId(BigInteger userId) {
        this.userId = userId;
    }

    public String getOs() {
        return os;
    }

    public void setOs(String os) {
        this.os = os;
    }

    public String getDeviceMake() {
        return deviceMake;
    }

    public void setDeviceMake(String deviceMake) {
        this.deviceMake = deviceMake;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Date getFirstTimeLogin() {
        return firstTimeLogin;
    }

    public void setFirstTimeLogin(Date firstTimeLogin) {
        this.firstTimeLogin = firstTimeLogin;
    }

    public Date getLastLogin() {
        return lastLogin;
    }

    public void setLastLogin(Date lastLogin) {
        this.lastLogin = lastLogin;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public Timestamp getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(Timestamp dateCreated) {
        this.dateCreated = dateCreated;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getInTrash() {
        return inTrash;
    }

    public void setInTrash(String inTrash) {
        this.inTrash = inTrash;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getBrowser() {
        return browser;
    }

    public void setBrowser(String browser) {
        this.browser = browser;
    }

    public BigInteger getIsTrusted() {
        return isTrusted;
    }

    public void setIsTrusted(BigInteger isTrusted) {
        this.isTrusted = isTrusted;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        SpIbDevices that = (SpIbDevices) o;

        if (id != that.id) return false;
        if (clientId != null ? !clientId.equals(that.clientId) : that.clientId != null) return false;
        if (userId != null ? !userId.equals(that.userId) : that.userId != null) return false;
        if (os != null ? !os.equals(that.os) : that.os != null) return false;
        if (deviceMake != null ? !deviceMake.equals(that.deviceMake) : that.deviceMake != null) return false;
        if (location != null ? !location.equals(that.location) : that.location != null) return false;
        if (firstTimeLogin != null ? !firstTimeLogin.equals(that.firstTimeLogin) : that.firstTimeLogin != null)
            return false;
        if (lastLogin != null ? !lastLogin.equals(that.lastLogin) : that.lastLogin != null) return false;
        if (ipAddress != null ? !ipAddress.equals(that.ipAddress) : that.ipAddress != null) return false;
        if (dateCreated != null ? !dateCreated.equals(that.dateCreated) : that.dateCreated != null) return false;
        if (status != null ? !status.equals(that.status) : that.status != null) return false;
        if (inTrash != null ? !inTrash.equals(that.inTrash) : that.inTrash != null) return false;
        if (uuid != null ? !uuid.equals(that.uuid) : that.uuid != null) return false;

        return true;
    }

    @Override
    public int hashCode() {
        int result = id;
        result = 31 * result + (clientId != null ? clientId.hashCode() : 0);
        result = 31 * result + (userId != null ? userId.hashCode() : 0);
        result = 31 * result + (os != null ? os.hashCode() : 0);
        result = 31 * result + (deviceMake != null ? deviceMake.hashCode() : 0);
        result = 31 * result + (location != null ? location.hashCode() : 0);
        result = 31 * result + (firstTimeLogin != null ? firstTimeLogin.hashCode() : 0);
        result = 31 * result + (lastLogin != null ? lastLogin.hashCode() : 0);
        result = 31 * result + (ipAddress != null ? ipAddress.hashCode() : 0);
        result = 31 * result + (dateCreated != null ? dateCreated.hashCode() : 0);
        result = 31 * result + (status != null ? status.hashCode() : 0);
        result = 31 * result + (inTrash != null ? inTrash.hashCode() : 0);
        result = 31 * result + (uuid != null ? uuid.hashCode() : 0);
        return result;
    }
}
