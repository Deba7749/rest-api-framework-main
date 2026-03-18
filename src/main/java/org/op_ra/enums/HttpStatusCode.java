package org.op_ra.enums;

/**
 * Enum for HTTP status codes commonly used in API testing.
 * Provides type safety and better readability compared to hardcoded integers.
 */
public enum HttpStatusCode {

    // 2xx Success
    OK(200, "OK"),
    CREATED(201, "Created"),
    ACCEPTED(202, "Accepted"),
    NO_CONTENT(204, "No Content"),

    // 3xx Redirection
    MOVED_PERMANENTLY(301, "Moved Permanently"),
    FOUND(302, "Found"),
    NOT_MODIFIED(304, "Not Modified"),

    // 4xx Client Error
    BAD_REQUEST(400, "Bad Request"),
    UNAUTHORIZED(401, "Unauthorized"),
    FORBIDDEN(403, "Forbidden"),
    NOT_FOUND(404, "Not Found"),
    METHOD_NOT_ALLOWED(405, "Method Not Allowed"),
    CONFLICT(409, "Conflict"),
    UNPROCESSABLE_ENTITY(422, "Unprocessable Entity"),

    // 5xx Server Error
    INTERNAL_SERVER_ERROR(500, "Internal Server Error"),
    NOT_IMPLEMENTED(501, "Not Implemented"),
    BAD_GATEWAY(502, "Bad Gateway"),
    SERVICE_UNAVAILABLE(503, "Service Unavailable"),
    GATEWAY_TIMEOUT(504, "Gateway Timeout");

    private final int code;
    private final String reasonPhrase;

    HttpStatusCode(int code, String reasonPhrase) {
        this.code = code;
        this.reasonPhrase = reasonPhrase;
    }

    /**
     * Get the numeric status code
     * @return HTTP status code as integer
     */
    public int getCode() {
        return code;
    }

    /**
     * Get the reason phrase for the status code
     * @return HTTP status reason phrase
     */
    public String getReasonPhrase() {
        return reasonPhrase;
    }

    /**
     * Get status code as string
     * @return HTTP status code as string
     */
    public String getCodeAsString() {
        return String.valueOf(code);
    }

    @Override
    public String toString() {
        return code + " " + reasonPhrase;
    }
}
