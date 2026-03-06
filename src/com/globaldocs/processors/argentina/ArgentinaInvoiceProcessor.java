package com.globaldocs.processors.argentina;

import com.globaldocs.exceptions.DocumentProcessingException;
import com.globaldocs.models.Document;
import com.globaldocs.processors.InvoiceProcessor;

public class ArgentinaInvoiceProcessor implements InvoiceProcessor {
    @Override
    public void validate(Document document) throws DocumentProcessingException {
        System.out.println("[Argentina - AFIP] Validating Invoice: " + document.getId());
    }

    @Override
    public void process(Document document) throws DocumentProcessingException {
        System.out.println("[Argentina - AFIP] Processing Invoice. Generating mandatory CAE...");
    }

    @Override
    public void sign(Document document) throws DocumentProcessingException {
        System.out.println("[Argentina - AFIP] Signing Invoice electrónicamente.");
    }
}
