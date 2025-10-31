package com.tangazoletu.spotcashPortalEngine.entity;

import java.math.BigDecimal;

public class Clients {
    String CLIENTNAME;//clientName
    BigDecimal CLIENTID;//clientId;

    public String getCLIENTNAME() {
        return CLIENTNAME;
    }

    public void setCLIENTNAME(String CLIENTNAME) {
        this.CLIENTNAME = CLIENTNAME;
    }

    public BigDecimal getCLIENTID() {
        return CLIENTID;
    }

    public void setCLIENTID(BigDecimal CLIENTID) {
        this.CLIENTID = CLIENTID;
    }

}
