package dev.godsendjoseph.qp_blog_api.httpclient;

import tools.jackson.databind.JsonNode;

public interface HttpApiClient {
    HttpApiResponse<JsonNode> get(String path, RequestOptions options);
    <T> HttpApiResponse<T> get(String path, Class<T> responseType, RequestOptions options);

    HttpApiResponse<JsonNode> post(String path, Object body, RequestOptions options);
    <T> HttpApiResponse<T> post(String path, Object body, Class<T> responseType, RequestOptions options);

    HttpApiResponse<JsonNode> put(String path, Object body, RequestOptions options);
    <T> HttpApiResponse<T> put(String path, Object body, Class<T> responseType, RequestOptions options);

    HttpApiResponse<JsonNode> patch(String path, Object body, RequestOptions options);
    <T> HttpApiResponse<T> patch(String path, Object body, Class<T> responseType, RequestOptions options);

    HttpApiResponse<JsonNode> delete(String path, RequestOptions options);
    <T> HttpApiResponse<T> delete(String path, Class<T> responseType, RequestOptions options);
}