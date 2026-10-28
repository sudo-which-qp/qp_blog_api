package dev.godsendjoseph.qp_blog_api.httpclient;

public class ApiHttpException extends RuntimeException {
    private final int statusCode;

    public ApiHttpException(int statusCode, String message) {
        super("HTTP " + statusCode + ": " + message);
        this.statusCode = statusCode;
    }

    public int getStatusCode() { return statusCode; }
}