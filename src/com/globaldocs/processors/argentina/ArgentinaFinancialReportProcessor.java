package com.globaldocs.processors.argentina;

import com.globaldocs.exceptions.DocumentProcessingException;
import com.globaldocs.models.Document;
import com.globaldocs.processors.FinancialReportProcessor;

public class ArgentinaFinancialReportProcessor implements FinancialReportProcessor {
    @Override
    public void validate(Document document) throws DocumentProcessingException {
        System.out.println("[Argentina] Validating Financial Report: " + document.getId());
    }

    @Override
    public void process(Document document) throws DocumentProcessingException {
        System.out.println("[Argentina] Processing Financial Report.");
    }

    @Override
    public void sign(Document document) throws DocumentProcessingException {
        System.out.println("[Argentina] Signing Financial Report.");
    }
}
