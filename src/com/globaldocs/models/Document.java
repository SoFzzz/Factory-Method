package com.globaldocs.models;

public class Document {
    private final String id;
    private final DocumentType type;
    private final String format; // .pdf, .docx, .xml, etc.
    private final Country country;
    private final String content;

    public Document(String id, DocumentType type, String format, Country country, String content) {
        this.id = id;
        this.type = type;
        this.format = format;
        this.country = country;
        this.content = content;
    }

    public String getId() {
        return id;
    }

    public DocumentType getType() {
        return type;
    }

    public Country getCountry() {
        return country;
    }

    @Override
    public String toString() {
        return "Document{" +
                "id='" + id + '\'' +
                ", type=" + type +
                ", format='" + format + '\'' +
                ", country=" + country +
                '}';
    }
}
