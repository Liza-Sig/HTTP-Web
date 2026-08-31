package ru.netology;

import org.apache.commons.fileupload.RequestContext;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class SimpleRequestContext implements RequestContext {
    private final List<String> headers;
    private final byte[] body;

    public SimpleRequestContext(List<String> headers, byte[] body) {
        this.headers = headers;
        this.body = body;
    }

    @Override
    public String getCharacterEncoding() {
        return StandardCharsets.UTF_8.name();
    }

    @Override
    public String getContentType() {
        for (String header : headers) {
            if (header.toLowerCase().startsWith("content-type:")) {
                return header.substring("content-type:".length()).trim();
            }
        }

        return null;
    }

    @Override
    public int getContentLength() {
        return body.length;
    }

    @Override
    public InputStream getInputStream() throws IOException {
        return new ByteArrayInputStream(body);
    }
}
