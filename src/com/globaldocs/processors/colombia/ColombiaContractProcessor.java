package com.globaldocs.processors.colombia;

import com.globaldocs.exceptions.DocumentProcessingException;
import com.globaldocs.models.Document;
import com.globaldocs.processors.ContractProcessor;

public class ColombiaContractProcessor implements ContractProcessor {
    @Override
    public void validate(Document document) throws DocumentProcessingException {
        System.out.println("[Colombia] Validating Contract: " + document.getId());
    }

    @Override
    public void process(Document document) throws DocumentProcessingException {
        System.out.println("[Colombia] Processing Contract y verificando notarial seals.");
    }

    @Override
    public void sign(Document document) throws DocumentProcessingException {
        System.out.println("[Colombia] Signing Contract.");
    }
}
