package com.globaldocs.processors.chile;

import com.globaldocs.exceptions.DocumentProcessingException;
import com.globaldocs.models.Document;
import com.globaldocs.processors.TaxDeclarationProcessor;

public class ChileTaxDeclarationProcessor implements TaxDeclarationProcessor {
    @Override
    public void validate(Document document) throws DocumentProcessingException {
        System.out.println("[Chile - SII] Validating Declaración Tributaria: " + document.getId());
    }

    @Override
    public void process(Document document) throws DocumentProcessingException {
        System.out.println("[Chile - SII] Processing Declaración Tributaria.");
    }

    @Override
    public void sign(Document document) throws DocumentProcessingException {
        System.out.println("[Chile - SII] Signing Declaración Tributaria.");
    }
}
