package com.tangazoletu.spotcashPortalEngine.entity;

import lombok.*;

import javax.persistence.*;
import java.math.BigInteger;
import java.util.Date;

@Entity
@Table(name = "SP_USERS")
@Data
@EqualsAndHashCode
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SpUser {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SP_USERS_SEQ")
    @SequenceGenerator(name = "SP_USERS_SEQ", sequenceName = "SP_USERS_SEQ", allocationSize = 1)
    @Column(name = "ID")
    private BigInteger id;

    @JoinColumn(name = "CLIENT_ID", referencedColumnName = "ID")
    @ManyToOne(optional = false)
    private SpClient client;

    @Column(name = "USERNAME")
    private String username;

    @Column(name = "FIRST_NAME")
    private String firstName;

    @Column(name = "MIDDLE_NAME")
    private String middleName;

    @Column(name = "LAST_NAME")
    private String lastName;

    @Column(name = "ACTIVE_STATUS")
    private Integer activeStatus;

    @Column(name = "CREATED_BY")
    private String createdBy;

    @Column(name = "EMAIL")
    private String email;

    @Column(name = "MSISDN")
    private String msisdn;

    @Column(name = "LAST_LOGIN")
    private Date lastLogin;

    @Column(name = "LAST_PASSWORD_CHANGE")
    private Date lastPasswordChange;

    @Column(name = "INTRASH")
    private String inTrash;

    @Column(name = "DATE_CREATED")
    private Date dateCreated;

    @Column(name = "LAST_EDIT")
    private Date lastEdit;

    @Column(name = "PASSWORD")
    private String password;

    @Column(name = "AGENT_ID")
    private BigInteger agentId;

    @Column(name = "ISNEW")
    private String isNew;
}
