package com.globaldocs.processors.mexico;

import com.globaldocs.exceptions.DocumentProcessingException;
import com.globaldocs.models.Document;
import com.globaldocs.processors.InvoiceProcessor;

public class MexicoInvoiceProcessor implements InvoiceProcessor {
    @Override
    public void validate(Document document) throws DocumentProcessingException {
        System.out.println("[México - SAT] Validating CFDI: " + document.getId());
    }

    @Override
    public void process(Document document) throws DocumentProcessingException {
        System.out.println("[México - SAT] Processing Invoice. Generating fiscal stamp...");
    }

    @Override
    public void sign(Document document) throws DocumentProcessingException {
        System.out.println("[México - SAT] Signing Invoice with SAT e.signature.");
    }
}
