package com.globaldocs.processors.argentina;

import com.globaldocs.exceptions.DocumentProcessingException;
import com.globaldocs.models.Document;
import com.globaldocs.processors.ContractProcessor;

public class ArgentinaContractProcessor implements ContractProcessor {
    @Override
    public void validate(Document document) throws DocumentProcessingException {
        System.out.println("[Argentina] Validating Contract: " + document.getId());
    }

    @Override
    public void process(Document document) throws DocumentProcessingException {
        System.out.println("[Argentina] Processing Contract.");
    }

    @Override
    public void sign(Document document) throws DocumentProcessingException {
        System.out.println("[Argentina] Signing Contract.");
    }
}
