package ru.netology;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.FileUploadException;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.apache.http.NameValuePair;
import org.apache.http.client.utils.URLEncodedUtils;

import java.io.IOException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class Request {
    private final String method;
    private final String path;
    private final List<String> headers;
    private final String body;
    private final List<NameValuePair> queryParams;
    private final List<NameValuePair> postParams;
    private final List<Part> parts;

    public Request(String method, String path, List<String> headers, String body) {
        this.method = method;
        this.path = path;
        this.headers = headers;
        this.body = body;
        this.queryParams = URLEncodedUtils.parse(URI.create(path), StandardCharsets.UTF_8);
        this.postParams = URLEncodedUtils.parse(body, StandardCharsets.UTF_8);
        this.parts = parseParts();
    }
    private List<Part> parseParts() {
        List<Part> parts = new ArrayList<>();

        if (!isMultipart()) {
            return parts;
        }
        try {
            DiskFileItemFactory factory = new DiskFileItemFactory();
            ServletFileUpload upload = new ServletFileUpload(factory);

            byte[] bodyBytes = body.getBytes(StandardCharsets.ISO_8859_1);
            List<FileItem> items = upload.parseRequest(
                    new SimpleRequestContext(headers, bodyBytes)
            );

            for (FileItem item : items) {
                String value = item.isFormField()
                        ? item.getString(StandardCharsets.UTF_8.name())
                        : null;

                parts.add(new Part(
                        item.getFieldName(),
                        item.getName(),
                        item.getContentType(),
                        value
                ));
            }
        } catch (FileUploadException | IOException e) {
            e.printStackTrace();
        }

        return parts;
    }

    private boolean isMultipart() {
        for (String header : headers) {
            if (header.toLowerCase().startsWith("content-type:")
                    && header.toLowerCase().contains("multipart/form-data")) {
                return true;
            }
        }

        return false;
    }

    public List<Part> getParts() {
        return parts;
    }

    public List<Part> getPart(String name) {
        return parts.stream()
                .filter(part -> part.getName().equals(name))
                .toList();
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
