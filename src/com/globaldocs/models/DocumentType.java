package com.globaldocs.models;

public enum DocumentType {
    INVOICE("Electronic Invoice"),
    CONTRACT("Legal Contract"),
    FINANCIAL_REPORT("Financial Report"),
    CERTIFICATE("Certificado Digital"),
    TAX_DECLARATION("Declaración Tributaria");

    private final String description;

    DocumentType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
