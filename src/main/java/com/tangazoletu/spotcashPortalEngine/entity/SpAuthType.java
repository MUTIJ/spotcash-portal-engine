package com.tangazoletu.spotcashPortalEngine.entity;

import lombok.*;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SP_AUTH_TYPES")
@EqualsAndHashCode
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class SpAuthType {
    @Id
    @Column(name = "ID")
    private Long id;
    @Column(name = "AUTH_TYPE")
    private String authType;
    @Column(name = "INTRASH")
    private String intrash;

}

