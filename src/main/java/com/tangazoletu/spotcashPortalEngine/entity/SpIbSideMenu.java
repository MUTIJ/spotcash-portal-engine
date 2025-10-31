package com.tangazoletu.spotcashPortalEngine.entity;

import lombok.Data;

import javax.persistence.*;
import java.math.BigInteger;
@Entity
@Table(name = "SP_IB_SIDEMENU")
@Data
public class SpIbSideMenu {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sp_ib_sidemenu_seq")
    @SequenceGenerator(name = "sp_ib_sidemenu_seq", sequenceName = "SP_IB_SIDEMENU_SEQ", allocationSize = 1)
    @Column(name = "ID", nullable = false)
    private BigInteger id;

    @Column(name = "CLIENT_ID")
    private BigInteger clientId;

    @Column(name = "STATUS")
    private Integer status;

    @Column(name = "POSITION")
    private String position;

    @Column(name = "CHILDOF")
    private String childOf;

    @Column(name = "TITLE")
    private String title;

    @Column(name = "MENU_DESCRIPTION")
    private String menuDescription;

    @Column(name = "ICON")
    private String icon;

    @Column(name = "LINK")
    private String link;

    @Column(name = "CREATED_BY")
    private String createdBy;

    @Column(name = "IS_DASHBOARD_MENU")
    private String isDashboardMenu;

    @Column(name = "DASHBOARD_IMAGE")
    private String dashboardImage;

}

