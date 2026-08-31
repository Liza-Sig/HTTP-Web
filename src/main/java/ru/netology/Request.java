package ru.netology;

import org.apache.http.NameValuePair;
import org.apache.http.client.utils.URLEncodedUtils;

import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class Request {
    private final String method;
    private final String path;
    private final List<String> headers;
    private final String body;
    private final List<NameValuePair> queryParams;
    private final List<NameValuePair> postParams;

    public Request(String method, String path, List<String> headers, String body) {
        this.method = method;
        this.path = path;
        this.headers = headers;
        this.body = body;
        this.queryParams = URLEncodedUtils.parse(URI.create(path), StandardCharsets.UTF_8);
        this.postParams = URLEncodedUtils.parse(body, StandardCharsets.UTF_8);
    }

    public String getMethod() {
        return method;
    }

    public String getPath() {
        int questionIndex = path.indexOf('?');
        if (questionIndex == -1){
            return path;
        }
       return path.substring(0, questionIndex);
    }

    public List<String> getHeaders() {
        return headers;
    }

    public String getBody() {
        return body;
    }
    public List<NameValuePair> getQueryParams(){
        return queryParams;
    }
    public String getQueryParam(String name){
        return queryParams.stream()
                .filter(param -> param.getName().equals(name))
                .map(NameValuePair::getValue)
                .findFirst()
                .orElse(null);
    }
    public List<NameValuePair> getPostParams() {
        return postParams;
    }

    public List<String> getPostParam(String name) {
        return postParams.stream()
                .filter(param -> param.getName().equals(name))
                .map(NameValuePair::getValue)
                .toList();
    }
}
