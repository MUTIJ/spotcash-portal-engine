package com.tangazoletu.spotcashPortalEngine.dto;

import com.google.gson.annotations.SerializedName;
import lombok.Data;

@Data
public class UssdTransactionTemplateRequest {


        @SerializedName("action")
        private String formAction;

        @SerializedName("cell")
        private String cell;

        @SerializedName("client_id")
        private String clientId;

        @SerializedName("serviceCode")
        private String serviceCode;

        @SerializedName("templateName")
        private String templateName;

        @SerializedName("messageTemplate")
        private String messageTemplate;

        @SerializedName("f")
        private String formName;


    }
