package ru.netology;

public class Part {
    private final String name;
    private final String fileName;
    private final String contentType;
    private final String value;

    public Part(String name, String fileName, String contentType, String value) {
        this.name = name;
        this.fileName = fileName;
        this.contentType = contentType;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public String getFileName() {
        return fileName;
    }

    public String getContentType() {
        return contentType;
    }

    public String getValue() {
        return value;
    }

    public boolean isFile() {
        return fileName != null;
    }
}
