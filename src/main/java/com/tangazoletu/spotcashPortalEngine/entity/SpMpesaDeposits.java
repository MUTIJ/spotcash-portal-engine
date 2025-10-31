package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author babaliam
 */
@Entity
@Table(name = "SP_MPESA_DEPOSITS")
@XmlRootElement
@NamedQueries({
        @NamedQuery(name = "SpMpesaDeposits.findAll", query = "SELECT b FROM SpMpesaDeposits b"),
        @NamedQuery(name = "SpMpesaDeposits.findById", query = "SELECT b FROM SpMpesaDeposits b WHERE b.id = :id"),
        @NamedQuery(name = "SpMpesaDeposits.findByThirdpartytrxid", query = "SELECT b FROM SpMpesaDeposits b WHERE b.thirdpartytrxid = :thirdpartytrxid"),
        @NamedQuery(name = "SpMpesaDeposits.findByCommandid", query = "SELECT b FROM SpMpesaDeposits b WHERE b.commandid = :commandid"),
        @NamedQuery(name = "SpMpesaDeposits.findByPrimaryparty", query = "SELECT b FROM SpMpesaDeposits b WHERE b.primaryparty = :primaryparty"),
        @NamedQuery(name = "SpMpesaDeposits.findByReceiverparty", query = "SELECT b FROM SpMpesaDeposits b WHERE b.receiverparty = :receiverparty"),
        @NamedQuery(name = "SpMpesaDeposits.findByAmount", query = "SELECT b FROM SpMpesaDeposits b WHERE b.amount = :amount"),
        @NamedQuery(name = "SpMpesaDeposits.findByTrxstatus", query = "SELECT b FROM SpMpesaDeposits b WHERE b.trxstatus = :trxstatus"),
        @NamedQuery(name = "SpMpesaDeposits.findByReturncode", query = "SELECT b FROM SpMpesaDeposits b WHERE b.returncode = :returncode"),
        @NamedQuery(name = "SpMpesaDeposits.findByTrxdesc", query = "SELECT b FROM SpMpesaDeposits b WHERE b.trxdesc = :trxdesc"),
        @NamedQuery(name = "SpMpesaDeposits.findByMpesatrxid", query = "SELECT b FROM SpMpesaDeposits b WHERE b.mpesatrxid = :mpesatrxid"),
        @NamedQuery(name = "SpMpesaDeposits.findByTimeinitiated", query = "SELECT b FROM SpMpesaDeposits b WHERE b.timeinitiated = :timeinitiated"),
        @NamedQuery(name = "SpMpesaDeposits.findByTimecompleted", query = "SELECT b FROM SpMpesaDeposits b WHERE b.timecompleted = :timecompleted"),
        @NamedQuery(name = "SpMpesaDeposits.findByFailcount", query = "SELECT b FROM SpMpesaDeposits b WHERE b.failcount = :failcount"),
        @NamedQuery(name = "SpMpesaDeposits.findByConversationid", query = "SELECT b FROM SpMpesaDeposits b WHERE b.conversationid = :conversationid"),
        @NamedQuery(name = "SpMpesaDeposits.findByOrigconversationid", query = "SELECT b FROM SpMpesaDeposits b WHERE b.origconversationid = :origconversationid"),
        @NamedQuery(name = "SpMpesaDeposits.findByWorkingbal", query = "SELECT b FROM SpMpesaDeposits b WHERE b.workingbal = :workingbal"),
        @NamedQuery(name = "SpMpesaDeposits.findByFloatbal", query = "SELECT b FROM SpMpesaDeposits b WHERE b.floatbal = :floatbal"),
        @NamedQuery(name = "SpMpesaDeposits.findByChargesbal", query = "SELECT b FROM SpMpesaDeposits b WHERE b.chargesbal = :chargesbal"),
        @NamedQuery(name = "SpMpesaDeposits.findByRetries", query = "SELECT b FROM SpMpesaDeposits b WHERE b.retries = :retries"),
        @NamedQuery(name = "SpMpesaDeposits.findByTrxref", query = "SELECT b FROM SpMpesaDeposits b WHERE b.trxref = :trxref"),
        @NamedQuery(name = "SpMpesaDeposits.findByStatusquery", query = "SELECT b FROM SpMpesaDeposits b WHERE b.statusquery = :statusquery"),
        @NamedQuery(name = "SpMpesaDeposits.findByTrxtype", query = "SELECT b FROM SpMpesaDeposits b WHERE b.trxtype = :trxtype"),
        @NamedQuery(name = "SpMpesaDeposits.findByThirdpartycallbackstatus", query = "SELECT b FROM SpMpesaDeposits b WHERE b.thirdpartycallbackstatus = :thirdpartycallbackstatus"),
        @NamedQuery(name = "SpMpesaDeposits.findByThirdpartycallbackresponse", query = "SELECT b FROM SpMpesaDeposits b WHERE b.thirdpartycallbackresponse = :thirdpartycallbackresponse"),
        @NamedQuery(name = "SpMpesaDeposits.findByThirdpartycallbackurl", query = "SELECT b FROM SpMpesaDeposits b WHERE b.thirdpartycallbackurl = :thirdpartycallbackurl"),
        @NamedQuery(name = "SpMpesaDeposits.findByThirdpartycallbackmethod", query = "SELECT b FROM SpMpesaDeposits b WHERE b.thirdpartycallbackmethod = :thirdpartycallbackmethod"),
        @NamedQuery(name = "SpMpesaDeposits.findByOrgid", query = "SELECT b FROM SpMpesaDeposits b WHERE b.orgid = :orgid"),
        @NamedQuery(name = "SpMpesaDeposits.findByOrgname", query = "SELECT b FROM SpMpesaDeposits b WHERE b.orgname = :orgname"),
        @NamedQuery(name = "SpMpesaDeposits.findByReceiver", query = "SELECT b FROM SpMpesaDeposits b WHERE b.receiver = :receiver"),
        @NamedQuery(name = "SpMpesaDeposits.findByIntermediatestatus", query = "SELECT b FROM SpMpesaDeposits b WHERE b.intermediatestatus = :intermediatestatus"),
        @NamedQuery(name = "SpMpesaDeposits.findByMpesaregisteredname", query = "SELECT b FROM SpMpesaDeposits b WHERE b.mpesaregisteredname = :mpesaregisteredname"),
        @NamedQuery(name = "SpMpesaDeposits.findByUtilitybalance", query = "SELECT b FROM SpMpesaDeposits b WHERE b.utilitybalance = :utilitybalance")})
public class SpMpesaDeposits implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "SP_MPESA_DEPOSITS_SEQ")
    @SequenceGenerator(name = "SP_MPESA_DEPOSITS_SEQ", sequenceName = "SP_MPESA_DEPOSITS_SEQ", allocationSize = 1)
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID")
    private BigDecimal id;
    @Size(max = 100)
    @Column(name = "THIRDPARTYTRXID")
    private String thirdpartytrxid;
    @Size(max = 100)
    @Column(name = "COMMANDID")
    private String commandid;
    @Size(max = 20)
    @Column(name = "PRIMARYPARTY")
    private String primaryparty;
    @Size(max = 20)
    @Column(name = "RECEIVERPARTY")
    private String receiverparty;
    @Size(max = 100)
    @Column(name = "AMOUNT")
    private String amount;
    @Size(max = 20)
    @Column(name = "TRXSTATUS")
    private String trxstatus;
    @Size(max = 20)
    @Column(name = "RETURNCODE")
    private String returncode;
    @Size(max = 20)
    @Column(name = "TRXDESC")
    private String trxdesc;
    @Size(max = 20)
    @Column(name = "MPESATRXID")
    private String mpesatrxid;
    @Size(max = 20)
    @Column(name = "TIMEINITIATED")
    private String timeinitiated;
    @Size(max = 20)
    @Column(name = "TIMECOMPLETED")
    private String timecompleted;
    @Size(max = 20)
    @Column(name = "FAILCOUNT")
    private String failcount;
    @Size(max = 100)
    @Column(name = "CONVERSATIONID")
    private String conversationid;
    @Size(max = 100)
    @Column(name = "ORIGCONVERSATIONID")
    private String origconversationid;
    @Size(max = 20)
    @Column(name = "WORKINGBAL")
    private String workingbal;
    @Size(max = 20)
    @Column(name = "FLOATBAL")
    private String floatbal;
    @Size(max = 20)
    @Column(name = "CHARGESBAL")
    private String chargesbal;
    @Size(max = 20)
    @Column(name = "RETRIES")
    private String retries;
    @Size(max = 20)
    @Column(name = "TRXREF")
    private String trxref;
    @Size(max = 20)
    @Column(name = "STATUSQUERY")
    private String statusquery;
    @Size(max = 20)
    @Column(name = "TRXTYPE")
    private String trxtype;
    @Size(max = 100)
    @Column(name = "THIRDPARTYCALLBACKSTATUS")
    private String thirdpartycallbackstatus;
    @Size(max = 100)
    @Column(name = "THIRDPARTYCALLBACKRESPONSE")
    private String thirdpartycallbackresponse;
    @Size(max = 100)
    @Column(name = "THIRDPARTYCALLBACKURL")
    private String thirdpartycallbackurl;
    @Size(max = 100)
    @Column(name = "THIRDPARTYCALLBACKMETHOD")
    private String thirdpartycallbackmethod;
    @Size(max = 20)
    @Column(name = "ORGID")
    private String orgid;
    @Size(max = 20)
    @Column(name = "ORGNAME")
    private String orgname;
    @Size(max = 20)
    @Column(name = "RECEIVER")
    private String receiver;
    @Size(max = 20)
    @Column(name = "INTERMEDIATESTATUS")
    private String intermediatestatus;
    @Size(max = 100)
    @Column(name = "MPESAREGISTEREDNAME")
    private String mpesaregisteredname;
    @Size(max = 20)
    @Column(name = "UTILITYBALANCE")
    private String utilitybalance;

    public SpMpesaDeposits() {
    }

    public SpMpesaDeposits(BigDecimal id) {
        this.id = id;
    }

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getThirdpartytrxid() {
        return thirdpartytrxid;
    }

    public void setThirdpartytrxid(String thirdpartytrxid) {
        this.thirdpartytrxid = thirdpartytrxid;
    }

    public String getCommandid() {
        return commandid;
    }

    public void setCommandid(String commandid) {
        this.commandid = commandid;
    }

    public String getPrimaryparty() {
        return primaryparty;
    }

    public void setPrimaryparty(String primaryparty) {
        this.primaryparty = primaryparty;
    }

    public String getReceiverparty() {
        return receiverparty;
    }

    public void setReceiverparty(String receiverparty) {
        this.receiverparty = receiverparty;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getTrxstatus() {
        return trxstatus;
    }

    public void setTrxstatus(String trxstatus) {
        this.trxstatus = trxstatus;
    }

    public String getReturncode() {
        return returncode;
    }

    public void setReturncode(String returncode) {
        this.returncode = returncode;
    }

    public String getTrxdesc() {
        return trxdesc;
    }

    public void setTrxdesc(String trxdesc) {
        this.trxdesc = trxdesc;
    }

    public String getMpesatrxid() {
        return mpesatrxid;
    }

    public void setMpesatrxid(String mpesatrxid) {
        this.mpesatrxid = mpesatrxid;
    }

    public String getTimeinitiated() {
        return timeinitiated;
    }

    public void setTimeinitiated(String timeinitiated) {
        this.timeinitiated = timeinitiated;
    }

    public String getTimecompleted() {
        return timecompleted;
    }

    public void setTimecompleted(String timecompleted) {
        this.timecompleted = timecompleted;
    }

    public String getFailcount() {
        return failcount;
    }

    public void setFailcount(String failcount) {
        this.failcount = failcount;
    }

    public String getConversationid() {
        return conversationid;
    }

    public void setConversationid(String conversationid) {
        this.conversationid = conversationid;
    }

    public String getOrigconversationid() {
        return origconversationid;
    }

    public void setOrigconversationid(String origconversationid) {
        this.origconversationid = origconversationid;
    }

    public String getWorkingbal() {
        return workingbal;
    }

    public void setWorkingbal(String workingbal) {
        this.workingbal = workingbal;
    }

    public String getFloatbal() {
        return floatbal;
    }

    public void setFloatbal(String floatbal) {
        this.floatbal = floatbal;
    }

    public String getChargesbal() {
        return chargesbal;
    }

    public void setChargesbal(String chargesbal) {
        this.chargesbal = chargesbal;
    }

    public String getRetries() {
        return retries;
    }

    public void setRetries(String retries) {
        this.retries = retries;
    }

    public String getTrxref() {
        return trxref;
    }

    public void setTrxref(String trxref) {
        this.trxref = trxref;
    }

    public String getStatusquery() {
        return statusquery;
    }

    public void setStatusquery(String statusquery) {
        this.statusquery = statusquery;
    }

    public String getTrxtype() {
        return trxtype;
    }

    public void setTrxtype(String trxtype) {
        this.trxtype = trxtype;
    }

    public String getThirdpartycallbackstatus() {
        return thirdpartycallbackstatus;
    }

    public void setThirdpartycallbackstatus(String thirdpartycallbackstatus) {
        this.thirdpartycallbackstatus = thirdpartycallbackstatus;
    }

    public String getThirdpartycallbackresponse() {
        return thirdpartycallbackresponse;
    }

    public void setThirdpartycallbackresponse(String thirdpartycallbackresponse) {
        this.thirdpartycallbackresponse = thirdpartycallbackresponse;
    }

    public String getThirdpartycallbackurl() {
        return thirdpartycallbackurl;
    }

    public void setThirdpartycallbackurl(String thirdpartycallbackurl) {
        this.thirdpartycallbackurl = thirdpartycallbackurl;
    }

    public String getThirdpartycallbackmethod() {
        return thirdpartycallbackmethod;
    }

    public void setThirdpartycallbackmethod(String thirdpartycallbackmethod) {
        this.thirdpartycallbackmethod = thirdpartycallbackmethod;
    }

    public String getOrgid() {
        return orgid;
    }

    public void setOrgid(String orgid) {
        this.orgid = orgid;
    }

    public String getOrgname() {
        return orgname;
    }

    public void setOrgname(String orgname) {
        this.orgname = orgname;
    }

    public String getReceiver() {
        return receiver;
    }

    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    public String getIntermediatestatus() {
        return intermediatestatus;
    }

    public void setIntermediatestatus(String intermediatestatus) {
        this.intermediatestatus = intermediatestatus;
    }

    public String getMpesaregisteredname() {
        return mpesaregisteredname;
    }

    public void setMpesaregisteredname(String mpesaregisteredname) {
        this.mpesaregisteredname = mpesaregisteredname;
    }

    public String getUtilitybalance() {
        return utilitybalance;
    }

    public void setUtilitybalance(String utilitybalance) {
        this.utilitybalance = utilitybalance;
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
        if (!(object instanceof SpMpesaDeposits)) {
            return false;
        }
        SpMpesaDeposits other = (SpMpesaDeposits) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.tl.spotcash.app.entity.SpMpesaDeposits[ id=" + id + " ]";
    }

}
