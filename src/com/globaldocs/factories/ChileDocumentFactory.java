package com.globaldocs.factories;

import com.globaldocs.processors.*;
import com.globaldocs.processors.chile.*;

public class ChileDocumentFactory implements DocumentProcessingFactory {
    @Override
    public InvoiceProcessor createInvoiceProcessor() {
        return new ChileInvoiceProcessor();
    }

    @Override
    public ContractProcessor createContractProcessor() {
        return new ChileContractProcessor();
    }

    @Override
    public FinancialReportProcessor createFinancialReportProcessor() {
        return new ChileFinancialReportProcessor();
    }

    @Override
    public CertificateProcessor createCertificateProcessor() {
        return new ChileCertificateProcessor();
    }

    @Override
    public TaxDeclarationProcessor createTaxDeclarationProcessor() {
        return new ChileTaxDeclarationProcessor();
    }
}
