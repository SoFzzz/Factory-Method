package com.globaldocs.exceptions;

public class DocumentProcessingException extends Exception {
    private final String documentId;

    public DocumentProcessingException(String message, String documentId) {
        super(message);
        this.documentId = documentId;
    }

    public String getDocumentId() {
        return documentId;
    }
}
