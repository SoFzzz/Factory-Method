package com.globaldocs.processors.colombia;

import com.globaldocs.exceptions.DocumentProcessingException;
import com.globaldocs.models.Document;
import com.globaldocs.processors.FinancialReportProcessor;

public class ColombiaFinancialReportProcessor implements FinancialReportProcessor {
    @Override
    public void validate(Document document) throws DocumentProcessingException {
        System.out.println("[Colombia] Validating Financial Report: " + document.getId() + " según normas NIIF.");
    }

    @Override
    public void process(Document document) throws DocumentProcessingException {
        System.out.println("[Colombia] Processing Financial Report.");
    }

    @Override
    public void sign(Document document) throws DocumentProcessingException {
        System.out.println("[Colombia] Signing Financial Report.");
    }
}
