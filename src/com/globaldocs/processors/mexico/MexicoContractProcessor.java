package com.globaldocs.processors.mexico;

import com.globaldocs.exceptions.DocumentProcessingException;
import com.globaldocs.models.Document;
import com.globaldocs.processors.ContractProcessor;

public class MexicoContractProcessor implements ContractProcessor {
    @Override
    public void validate(Document document) throws DocumentProcessingException {
        System.out.println("[México] Validating Contract: " + document.getId());
    }

    @Override
    public void process(Document document) throws DocumentProcessingException {
        System.out.println("[México] Processing Contract.");
    }

    @Override
    public void sign(Document document) throws DocumentProcessingException {
        System.out.println("[México] Signing Contract.");
    }
}
