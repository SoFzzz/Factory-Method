package com.globaldocs.factories;

import com.globaldocs.processors.*;
import com.globaldocs.processors.mexico.*;

public class MexicoDocumentFactory implements DocumentProcessingFactory {
    @Override
    public InvoiceProcessor createInvoiceProcessor() {
        return new MexicoInvoiceProcessor();
    }

    @Override
    public ContractProcessor createContractProcessor() {
        return new MexicoContractProcessor();
    }

    @Override
    public FinancialReportProcessor createFinancialReportProcessor() {
        return new MexicoFinancialReportProcessor();
    }

    @Override
    public CertificateProcessor createCertificateProcessor() {
        return new MexicoCertificateProcessor();
    }

    @Override
    public TaxDeclarationProcessor createTaxDeclarationProcessor() {
        return new MexicoTaxDeclarationProcessor();
    }
}
