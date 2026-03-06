package com.globaldocs.processors.argentina;

import com.globaldocs.exceptions.DocumentProcessingException;
import com.globaldocs.models.Document;
import com.globaldocs.processors.TaxDeclarationProcessor;

public class ArgentinaTaxDeclarationProcessor implements TaxDeclarationProcessor {
    @Override
    public void validate(Document document) throws DocumentProcessingException {
        System.out.println("[Argentina - AFIP] Validating Declaración Tributaria: " + document.getId());
    }

    @Override
    public void process(Document document) throws DocumentProcessingException {
        System.out.println("[Argentina - AFIP] Processing Declaración Tributaria.");
    }

    @Override
    public void sign(Document document) throws DocumentProcessingException {
        System.out.println("[Argentina - AFIP] Signing Declaración Tributaria.");
    }
}
