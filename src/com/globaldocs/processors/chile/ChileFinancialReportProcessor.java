package com.globaldocs.processors.chile;

import com.globaldocs.exceptions.DocumentProcessingException;
import com.globaldocs.models.Document;
import com.globaldocs.processors.FinancialReportProcessor;

public class ChileFinancialReportProcessor implements FinancialReportProcessor {
    @Override
    public void validate(Document document) throws DocumentProcessingException {
        System.out.println("[Chile] Validating Financial Report: " + document.getId());
    }

    @Override
    public void process(Document document) throws DocumentProcessingException {
        System.out.println("[Chile] Processing Financial Report.");
    }

    @Override
    public void sign(Document document) throws DocumentProcessingException {
        System.out.println("[Chile] Signing Financial Report.");
    }
}
