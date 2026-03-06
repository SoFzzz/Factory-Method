package com.globaldocs.processors.argentina;

import com.globaldocs.exceptions.DocumentProcessingException;
import com.globaldocs.models.Document;
import com.globaldocs.processors.CertificateProcessor;

public class ArgentinaCertificateProcessor implements CertificateProcessor {
    @Override
    public void validate(Document document) throws DocumentProcessingException {
        System.out.println("[Argentina] Validating Certificate: " + document.getId());
    }

    @Override
    public void process(Document document) throws DocumentProcessingException {
        System.out.println("[Argentina] Processing Certificate.");
    }

    @Override
    public void sign(Document document) throws DocumentProcessingException {
        System.out.println("[Argentina] Signing Certificate.");
    }
}
