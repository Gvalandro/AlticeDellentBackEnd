package com.altice;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigInteger;


public class LabseqDTO {

    @JsonProperty("n")
    private long n;

    @JsonProperty("value")
    private String value;

    public LabseqDTO(long n, BigInteger value) {
        this.n = n;
        this.value = value.toString();
    }

    public long getN() {
        return n;
    }

    public String getValue() {
        return value;
    }
}