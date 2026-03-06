package com.globaldocs.factories;

import com.globaldocs.processors.*;
import com.globaldocs.processors.argentina.*;

public class ArgentinaDocumentFactory implements DocumentProcessingFactory {
    @Override
    public InvoiceProcessor createInvoiceProcessor() {
        return new ArgentinaInvoiceProcessor();
    }

    @Override
    public ContractProcessor createContractProcessor() {
        return new ArgentinaContractProcessor();
    }

    @Override
    public FinancialReportProcessor createFinancialReportProcessor() {
        return new ArgentinaFinancialReportProcessor();
    }

    @Override
    public CertificateProcessor createCertificateProcessor() {
        return new ArgentinaCertificateProcessor();
    }

    @Override
    public TaxDeclarationProcessor createTaxDeclarationProcessor() {
        return new ArgentinaTaxDeclarationProcessor();
    }
}
