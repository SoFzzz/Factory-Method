package com.globaldocs.processors.mexico;

import com.globaldocs.exceptions.DocumentProcessingException;
import com.globaldocs.models.Document;
import com.globaldocs.processors.CertificateProcessor;

public class MexicoCertificateProcessor implements CertificateProcessor {
    @Override
    public void validate(Document document) throws DocumentProcessingException {
        System.out.println("[México] Validating Certificate: " + document.getId());
    }

    @Override
    public void process(Document document) throws DocumentProcessingException {
        System.out.println("[México] Processing Certificate.");
    }

    @Override
    public void sign(Document document) throws DocumentProcessingException {
        System.out.println("[México] Signing Certificate.");
    }
}
