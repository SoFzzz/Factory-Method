package com.globaldocs.processors;

import com.globaldocs.exceptions.DocumentProcessingException;
import com.globaldocs.models.Document;

public interface DocumentProcessor {
    void validate(Document document) throws DocumentProcessingException;
    void process(Document document) throws DocumentProcessingException;
    void sign(Document document) throws DocumentProcessingException;
}
