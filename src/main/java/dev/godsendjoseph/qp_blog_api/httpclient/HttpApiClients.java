package dev.godsendjoseph.qp_blog_api.httpclient;

public class HttpApiClients {
    public static HttpApiClient create(HttpClientConfig config) {
        return new HttpApiClientImpl(config);
    }
}
