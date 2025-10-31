package com.tangazoletu.spotcashPortalEngine.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

@Entity
@Table(name = "SP_CLIENTS_BRIDGE_STATUS")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SpClientBridgeStatus implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "SP_CLIENTS_BRIDGE_STATUS_SEQ")
    @SequenceGenerator(name = "SP_CLIENTS_BRIDGE_STATUS_SEQ", sequenceName = "SP_CLIENTS_BRIDGE_STATUS_SEQ", allocationSize = 1)
    @Column(name = "ID")
    private BigInteger id;

    @Column(name = "CLIENT_ID")
    private String clientId;
    @Column(name = "STATUS")
    private String status;
    @Column(name = "LAST_CHECKED")
    private Date lastChecked;

}
