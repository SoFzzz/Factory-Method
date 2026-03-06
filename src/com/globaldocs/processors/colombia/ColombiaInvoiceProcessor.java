package com.globaldocs.processors.colombia;

import com.globaldocs.exceptions.DocumentProcessingException;
import com.globaldocs.models.Document;
import com.globaldocs.processors.InvoiceProcessor;

public class ColombiaInvoiceProcessor implements InvoiceProcessor {
    @Override
    public void validate(Document document) throws DocumentProcessingException {
        System.out.println("[Colombia - DIAN] Validating Invoice: " + document.getId() + ". Verificando CUFE...");
    }

    @Override
    public void process(Document document) throws DocumentProcessingException {
        System.out.println("[Colombia - DIAN] Processing Invoice: " + document.getId());
    }

    @Override
    public void sign(Document document) throws DocumentProcessingException {
        System.out.println("[Colombia - DIAN] Signing Invoice con firma electrónica vigente.");
    }
}
