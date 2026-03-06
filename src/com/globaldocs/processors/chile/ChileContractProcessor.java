package com.globaldocs.processors.chile;

import com.globaldocs.exceptions.DocumentProcessingException;
import com.globaldocs.models.Document;
import com.globaldocs.processors.ContractProcessor;

public class ChileContractProcessor implements ContractProcessor {
    @Override
    public void validate(Document document) throws DocumentProcessingException {
        System.out.println("[Chile] Validating Contract: " + document.getId());
    }

    @Override
    public void process(Document document) throws DocumentProcessingException {
        System.out.println("[Chile] Processing Contract.");
    }

    @Override
    public void sign(Document document) throws DocumentProcessingException {
        System.out.println("[Chile] Signing Contract.");
    }
}
