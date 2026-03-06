package com.globaldocs.processors.mexico;

import com.globaldocs.exceptions.DocumentProcessingException;
import com.globaldocs.models.Document;
import com.globaldocs.processors.TaxDeclarationProcessor;

public class MexicoTaxDeclarationProcessor implements TaxDeclarationProcessor {
    @Override
    public void validate(Document document) throws DocumentProcessingException {
        System.out.println("[México - SAT] Validating Declaración Tributaria: " + document.getId());
    }

    @Override
    public void process(Document document) throws DocumentProcessingException {
        System.out.println("[México - SAT] Processing Declaración Tributaria.");
    }

    @Override
    public void sign(Document document) throws DocumentProcessingException {
        System.out.println("[México - SAT] Signing Declaración Tributaria.");
    }
}
