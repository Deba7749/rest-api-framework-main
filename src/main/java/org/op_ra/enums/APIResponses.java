package org.op_ra.enums;

public enum APIResponses {
    BAD_REQUEST("Bad Request"),
    NOT_FOUND("Not Found"),
    UNAUTHORIZED("Unauthorized"),
    METHOD_NOT_ALLOWED("Method Not Allowed");


    public final String response;

    private APIResponses(String response) {
        this.response = response;
    }

}
