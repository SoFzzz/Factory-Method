package com.globaldocs.processors.chile;

import com.globaldocs.exceptions.DocumentProcessingException;
import com.globaldocs.models.Document;
import com.globaldocs.processors.CertificateProcessor;

public class ChileCertificateProcessor implements CertificateProcessor {
    @Override
    public void validate(Document document) throws DocumentProcessingException {
        System.out.println("[Chile] Validating Certificate: " + document.getId());
    }

    @Override
    public void process(Document document) throws DocumentProcessingException {
        System.out.println("[Chile] Processing Certificate.");
    }

    @Override
    public void sign(Document document) throws DocumentProcessingException {
        System.out.println("[Chile] Signing Certificate.");
    }
}
