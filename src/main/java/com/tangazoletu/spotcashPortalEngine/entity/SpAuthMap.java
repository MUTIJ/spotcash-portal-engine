package com.tangazoletu.spotcashPortalEngine.entity;

import lombok.*;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "SP_AUTH_MAP")
@Data
@EqualsAndHashCode
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SpAuthMap {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "SP_AUTH_MAP_SEQ")
    @SequenceGenerator(name = "SP_AUTH_MAP_SEQ", sequenceName = "SP_AUTH_MAP_SEQ", allocationSize = 1)
    @Column(name = "ID")
    private long id;
    @Column(name = "AGENT_ID")
    private Long agentId;
    @Column(name = "AUTH_ID")
    private Long authId;
    @Column(name = "CREATIONTIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date creationTime;
}

