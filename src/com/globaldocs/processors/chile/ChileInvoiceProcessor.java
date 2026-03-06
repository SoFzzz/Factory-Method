package com.globaldocs.processors.chile;

import com.globaldocs.exceptions.DocumentProcessingException;
import com.globaldocs.models.Document;
import com.globaldocs.processors.InvoiceProcessor;

public class ChileInvoiceProcessor implements InvoiceProcessor {
    @Override
    public void validate(Document document) throws DocumentProcessingException {
        System.out.println("[Chile - SII] Validating DTE (Documento Tributario Electrónico): " + document.getId());
    }

    @Override
    public void process(Document document) throws DocumentProcessingException {
        System.out.println("[Chile - SII] Processing Invoice DTE.");
    }

    @Override
    public void sign(Document document) throws DocumentProcessingException {
        System.out.println("[Chile - SII] Signing DTE.");
    }
}
