package com.globaldocs.processors.colombia;

import com.globaldocs.exceptions.DocumentProcessingException;
import com.globaldocs.models.Document;
import com.globaldocs.processors.TaxDeclarationProcessor;

public class ColombiaTaxDeclarationProcessor implements TaxDeclarationProcessor {
    @Override
    public void validate(Document document) throws DocumentProcessingException {
        System.out.println("[Colombia - DIAN] Validating Declaración Tributaria: " + document.getId());
    }

    @Override
    public void process(Document document) throws DocumentProcessingException {
        System.out.println("[Colombia - DIAN] Processing Declaración Tributaria.");
    }

    @Override
    public void sign(Document document) throws DocumentProcessingException {
        System.out.println("[Colombia - DIAN] Signing Declaración Tributaria.");
    }
}
