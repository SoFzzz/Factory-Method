package com.globaldocs.factories;

import com.globaldocs.processors.*;
import com.globaldocs.processors.colombia.*;

public class ColombiaDocumentFactory implements DocumentProcessingFactory {
    @Override
    public InvoiceProcessor createInvoiceProcessor() {
        return new ColombiaInvoiceProcessor();
    }

    @Override
    public ContractProcessor createContractProcessor() {
        return new ColombiaContractProcessor();
    }

    @Override
    public FinancialReportProcessor createFinancialReportProcessor() {
        return new ColombiaFinancialReportProcessor();
    }

    @Override
    public CertificateProcessor createCertificateProcessor() {
        return new ColombiaCertificateProcessor();
    }

    @Override
    public TaxDeclarationProcessor createTaxDeclarationProcessor() {
        return new ColombiaTaxDeclarationProcessor();
    }
}
