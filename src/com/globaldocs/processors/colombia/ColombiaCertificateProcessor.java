package com.globaldocs.processors.colombia;

import com.globaldocs.exceptions.DocumentProcessingException;
import com.globaldocs.models.Document;
import com.globaldocs.processors.CertificateProcessor;

public class ColombiaCertificateProcessor implements CertificateProcessor {
    @Override
    public void validate(Document document) throws DocumentProcessingException {
        System.out.println("[Colombia] Validating Digital Certificate: " + document.getId());
    }

    @Override
    public void process(Document document) throws DocumentProcessingException {
        System.out.println("[Colombia] Processing Digital Certificate.");
    }

    @Override
    public void sign(Document document) throws DocumentProcessingException {
        System.out.println("[Colombia] Signing Digital Certificate.");
    }
}
