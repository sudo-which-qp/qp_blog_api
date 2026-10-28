package dev.godsendjoseph.qp_blog_api.httpclient;

import java.util.Map;

public class HttpApiResponse<T> {
    private final int statusCode;
    private final Map<String, String> headers;
    private final byte[] body;
    private final T data;
    private final boolean success;

    public HttpApiResponse(int statusCode, Map<String, String> headers, byte[] body, T data, boolean success) {
        this.statusCode = statusCode;
        this.headers = headers;
        this.body = body;
        this.data = data;
        this.success = success;
    }

    public int getStatusCode() { return statusCode; }
    public Map<String, String> getHeaders() { return headers; }
    public byte[] getBody() { return body; }
    public T getData() { return data; }
    public boolean isSuccess() { return success; }
    public String getBodyAsString() { return new String(body); }
}
