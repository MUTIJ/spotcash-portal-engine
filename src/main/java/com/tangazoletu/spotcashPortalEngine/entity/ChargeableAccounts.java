package com.tangazoletu.spotcashPortalEngine.entity;

/**
 *
 * @author babaliam
 */
import javax.persistence.Transient;
import java.math.BigDecimal;

/**
 *
 * @author babaliam
 */
public class ChargeableAccounts {

     String DRPARTY;
     String CRPARTY;
     BigDecimal SPCOMMACCID;
     BigDecimal ISAMOUNTCHARGEABLE;//isAmountChargeable;*/
    @Transient
    Integer SERVICEID;//serviceId;
    @Transient
    Integer CLIENTID;//clientId;
    @Transient
    Integer AGENTSTOREID;//agentStoreId;
    @Transient
    String TRXPARTY;//trxParty;
    String FIELD;

     public String getDRPARTY() {
         return DRPARTY;
     }

     public void setDRPARTY(String DRPARTY) {
         this.DRPARTY = DRPARTY;
     }

     public String getCRPARTY() {
         return CRPARTY;
     }

     public void setCRPARTY(String CRPARTY) {
         this.CRPARTY = CRPARTY;
     }

     public BigDecimal getSPCOMMACCID() {
         return SPCOMMACCID;
     }

     public void setSPCOMMACCID(BigDecimal SPCOMMACCID) {
         this.SPCOMMACCID = SPCOMMACCID;
     }

     public BigDecimal getISAMOUNTCHARGEABLE() {
         return ISAMOUNTCHARGEABLE;
     }

     public void setISAMOUNTCHARGEABLE(BigDecimal ISAMOUNTCHARGEABLE) {
         this.ISAMOUNTCHARGEABLE = ISAMOUNTCHARGEABLE;
     }
    @Transient
    public Integer getSERVICEID() {
        return SERVICEID;
    }

    @Transient
    public void setSERVICEID(Integer SERVICEID) {
        this.SERVICEID = SERVICEID;
    }

    @Transient
    public Integer getCLIENTID() {
        return CLIENTID;
    }
    @Transient
    public void setCLIENTID(Integer CLIENTID) {
        this.CLIENTID = CLIENTID;
    }

    @Transient
    public Integer getAGENTSTOREID() {
        return AGENTSTOREID;
    }

    @Transient
    public void setAGENTSTOREID(Integer AGENTSTOREID) {
        this.AGENTSTOREID = AGENTSTOREID;
    }

    public String getTRXPARTY() {
        return TRXPARTY;
    }

    public void setTRXPARTY(String TRXPARTY) {
        this.TRXPARTY = TRXPARTY;
    }

    public String getFIELD() {
        return FIELD;
    }

    public void setFIELD(String FIELD) {
        this.FIELD = FIELD;
    }
}