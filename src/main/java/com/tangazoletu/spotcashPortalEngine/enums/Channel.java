package com.tangazoletu.spotcashPortalEngine.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum Channel {
    SPOTCASH_APP("4"),
    USSD ("1"),
    SPOTCASH_INTERNET_BANKING("9");

    private final String id;
    Channel(String id){this.id = id;}

    @JsonValue
    public String intValue() {return this.getId();}
}
