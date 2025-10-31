package com.tangazoletu.spotcashPortalEngine.entity;

import lombok.Data;
import javax.persistence.*;
import java.math.BigInteger;
import java.sql.Timestamp;

@Data
@Entity
@Table(name = "SP_IB_CONFIGURATIONS")
public class SpIbConfigurations {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SP_IB_CONFIGURATIONS_SEQ")
    @SequenceGenerator(name = "SP_IB_CONFIGURATIONS_SEQ", sequenceName = "SP_IB_CONFIGURATIONS_SEQ", allocationSize = 1)
    @Column(name = "ID", nullable = false)
    private BigInteger id;

    @Column(name = "CLIENT_ID")
    private BigInteger clientId;

    @Column(name = "OTP_LIFETIME")
    private String otpLifetime;

    @Column(name = "MAX_OTP_RETRIES")
    private String maxOtpRetries;

    @Column(name = "USE_CUSTOM_JOURNEY")
    private String useCustomJourney;

    @Column(name = "SMS_URL")
    private String smsUrl;

    @Column(name = "TERMS_AND_CONDITIONS")
    private String termsAndConditions;

    @Column(name = "PRIMARY_IDENTIFIER")
    private String primaryIdentifier;

    @Column(name = "MAX_DEVICES")
    private String maxDevices;

    @Lob
    @Column(name = "IB_SECURITY_QUESTIONS")
    private String ibSecurityQuestions;

    @Column(name = "IB_SECURITY_QSTN_RETRIES")
    private String ibSecurityQuestionRetries;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "IN_TRASH")
    private String inTrash;

    @Column(name = "DATE_CREATED")
    private Timestamp dateCreated;

    @Column(name = "LAST_UPDATED")
    private Timestamp lastUpdated;

    @Column(name = "PASSWORD_MIN_LENGTH")
    private BigInteger passwordMinLength;

    @Column(name = "PASSWORD_SPEC_CHARACTERS")
    private String passwordSpecialCharacters;

    @Column(name = "USE_RECEIPT_TEMPLATE")
    private BigInteger useReceiptTemplate;

    @Column(name = "NO_OF_QUESTIONS")
    private BigInteger noOfQuestions;

    @Column(name = "USE_CUSTOM_MENU")
    private BigInteger useCustomMenu;

    @Lob
    @Column(name = "DEFAULT_SERVICE_NOT_IN")
    private String defaultServiceNotIn;

    @Column(name = "USE_APP_FLYERS")
    private String useAppFlyers;

    @Column(name = "VALIDATE_IP_ADDRESS")
    private BigInteger validateIpAddress;
}

