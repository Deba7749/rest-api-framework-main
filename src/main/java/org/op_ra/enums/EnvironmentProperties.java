package org.op_ra.enums;

public enum EnvironmentProperties {

    /**
     * Enums to restrict the values used on environment files. Without using enums there can be created null pointer exceptions
     * because of typos.
     * Whenever a new value is added to property file, corresponding enum should be created here.
     */
    ENV,
    BASEURL,
    CLIENTID,
    CLIENTSECRET,
    AUTHTYPE,
    AUTHPREFIX,
    AUTHHEADER,
    APPLICATIONMODULE,
    BEARERTOKEN,
    ACCESSTOKENURL,
    SCOPE,
    AUDIENCE,
    USERNAME,
    PASSWORD,
    APIKEY,
    ORGANIZATIONIDHEADER;
}
