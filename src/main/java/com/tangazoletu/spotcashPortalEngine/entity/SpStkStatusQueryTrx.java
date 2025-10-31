package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import javax.xml.bind.annotation.XmlRootElement;
import java.math.BigInteger;
import java.util.Date;

@Entity
@Table(name = "SP_STK_STATUS_QUERY_TRX")
@XmlRootElement
@NamedQueries({
        @NamedQuery(name = "SpStkStatusQueryTrx.findAll", query = "SELECT s FROM SpStkStatusQueryTrx s"),
        @NamedQuery(name = "SpStkStatusQueryTrx.findByMsisdn", query = "SELECT s FROM SpStkStatusQueryTrx s WHERE s.msisdn = :msisdn"),
        @NamedQuery(name = "SpStkStatusQueryTrx.findByClient_id", query = "SELECT s FROM SpStkStatusQueryTrx s WHERE s.client_id = :client_id"),
        @NamedQuery(name = "SpStkStatusQueryTrx.findByStatus", query = "SELECT s FROM SpStkStatusQueryTrx s WHERE s.status = :status"),
        @NamedQuery(name = "SpStkStatusQueryTrx.findByCustomerName", query = "SELECT s FROM SpStkStatusQueryTrx s WHERE s.customer_name = :customer_name"),
        @NamedQuery(name = "SpStkStatusQueryTrx.findByReference", query = "SELECT s FROM SpStkStatusQueryTrx s WHERE s.reference = :reference"),
        @NamedQuery(name = "SpStkStatusQueryTrx.findByTimeInitiated", query = "SELECT s FROM SpStkStatusQueryTrx s WHERE s.request_time = :request_time"),
        @NamedQuery(name = "SpStkStatusQueryTrx.findByBusinessNumber", query = "SELECT s FROM SpStkStatusQueryTrx s WHERE s.busines_number = :busines_number"),
        @NamedQuery(name = "SpStkStatusQueryTrx.findByToAccount", query = "SELECT s FROM SpStkStatusQueryTrx s WHERE s.to_account = :to_account"),
        @NamedQuery(name = "SpStkStatusQueryTrx.findByServiceId", query = "SELECT s FROM SpStkStatusQueryTrx s WHERE s.service_id = :service_id"),
        @NamedQuery(name = "SpStkStatusQueryTrx.findByDescription", query = "SELECT s FROM SpStkStatusQueryTrx s WHERE s.description = :description"),
        @NamedQuery(name = "SpStkStatusQueryTrx.findByTimeCompleted", query = "SELECT s FROM SpStkStatusQueryTrx s WHERE s.time_completed = :time_completed"),
        @NamedQuery(name = "SpStkStatusQueryTrx.findByTransactionID", query = "SELECT s FROM SpStkStatusQueryTrx s WHERE s.trxid = :trxid"),
        @NamedQuery(name = "SpStkStatusQueryTrx.findByCheckoutRequestID", query = "SELECT s FROM SpStkStatusQueryTrx s WHERE s.checkoutRequestId = :checkoutRequestId"),
        @NamedQuery(name = "SpStkStatusQueryTrx.findByStatusQueryCount", query = "SELECT s FROM SpStkStatusQueryTrx s WHERE s.statusQueryCount = :statusQueryCount"),
        @NamedQuery(name = "SpStkStatusQueryTrx.updateStatus", query = "UPDATE SpStkStatusQueryTrx SET status = :status, time_completed = :time_completed, description = :description WHERE trxid = :trxid"), // modify to be getting id
        @NamedQuery(name = "SpStkStatusQueryTrx.updateStatusByCheckoutRequestId", query = "UPDATE SpStkStatusQueryTrx SET status = :status WHERE checkoutRequestId = :checkoutRequestId"),
        @NamedQuery(name = "SpStkStatusQueryTrx.updateStatusByMerchantRequestId", query = "UPDATE SpStkStatusQueryTrx SET status = :status WHERE merchantRequestId = :merchantRequestId")
})
public class SpStkStatusQueryTrx {
    private static final long serialVersionUID = 1L;
    @Id
    @Column(name = "ID")
    private BigInteger id;
    @Column(name = "CLIENT_ID")
    private String client_id;

    public Date getRequest_time() {
        return request_time;
    }

    public void setRequest_time(Date request_time) {
        this.request_time = request_time;
    }

    @Column(name = "MSISDN")
    private String msisdn;

    @Column(name = "SERVICE_ID")
    private String service_id;

    @Column(name = "CUSTOMER_NAME")
    private String customer_name;

    @Column(name = "REQUEST_TIME")
    private Date request_time;

    @Column(name = "AMOUNT")
    private String amount;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "BUSINESS_NUMBER")
    private String busines_number;

    @Column(name = "TO_ACCOUNT")
    private String to_account;

    @Column(name = "DESCRIPTION")
    private String description;

    @Column(name = "TIME_COMPLETED")
    private Date time_completed;

    @Column(name = "TRX_ID")
    private String trxid;

    @Column(name = "CHECKOUTREQUESTID")
    private String checkoutRequestId;

    @Column(name = "STATUS_QUERY_COUNT")
    private BigInteger statusQueryCount;

    @Column(name = "LAST_STATUS_QUERY_TIME")
    private Date lastStatusQueryTime;

    @Column(name = "MERCHANT_REQUEST_ID")
    private String merchantRequestId;

    public BigInteger getId() {
        return id;
    }

    public void setId(BigInteger id) {
        this.id = id;
    }

    public String getTo_account() {
        return to_account;
    }

    public void setTo_account(String to_account) {
        this.to_account = to_account;
    }

    public String getBusines_number() {
        return busines_number;
    }

    private String reference;

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public void setBusines_number(String busines_number) {
        this.busines_number = busines_number;
    }

    public String getClient_id() {
        return client_id;
    }

    public void setClient_id(String client_id) {
        this.client_id = client_id;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public String getService_id() {
        return service_id;
    }

    public void setService_id(String service_id) {
        this.service_id = service_id;
    }

    public String getCustomer_name() {
        return customer_name;
    }

    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getTime_completed() {
        return time_completed;
    }

    public void setTime_completed(Date time_completed) {
        this.time_completed = time_completed;
    }

    public String getTrxid() {
        return trxid;
    }

    public void setTrxid(String trxid) {
        this.trxid = trxid;
    }

    public String getCheckoutRequestId() {
        return checkoutRequestId;
    }

    public void setCheckoutRequestId(String checkoutRequestId) {
        this.checkoutRequestId = checkoutRequestId;
    }

    public BigInteger getStatusQueryCount() {
        return statusQueryCount;
    }

    public void setStatusQueryCount(BigInteger statusQueryCount) {
        this.statusQueryCount = statusQueryCount;
    }

    public Date getLastStatusQueryTime() {
        return lastStatusQueryTime;
    }

    public void setLastStatusQueryTime(Date lastStatusQueryTime) {
        this.lastStatusQueryTime = lastStatusQueryTime;
    }

    public String getMerchantRequestId() {
        return merchantRequestId;
    }

    public void setMerchantRequestId(String merchantRequestId) {
        this.merchantRequestId = merchantRequestId;
    }
}