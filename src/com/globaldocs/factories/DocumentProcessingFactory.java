package com.globaldocs.factories;

import com.globaldocs.processors.*;

public interface DocumentProcessingFactory {
    InvoiceProcessor createInvoiceProcessor();

    ContractProcessor createContractProcessor();

    FinancialReportProcessor createFinancialReportProcessor();

    CertificateProcessor createCertificateProcessor();

    TaxDeclarationProcessor createTaxDeclarationProcessor();
}
