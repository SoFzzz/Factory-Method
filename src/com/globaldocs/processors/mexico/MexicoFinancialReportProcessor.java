package com.globaldocs.processors.mexico;

import com.globaldocs.exceptions.DocumentProcessingException;
import com.globaldocs.models.Document;
import com.globaldocs.processors.FinancialReportProcessor;

public class MexicoFinancialReportProcessor implements FinancialReportProcessor {
    @Override
    public void validate(Document document) throws DocumentProcessingException {
        System.out.println("[México] Validating Financial Report: " + document.getId());
    }

    @Override
    public void process(Document document) throws DocumentProcessingException {
        System.out.println("[México] Processing Financial Report.");
    }

    @Override
    public void sign(Document document) throws DocumentProcessingException {
        System.out.println("[México] Signing Financial Report.");
    }
}
