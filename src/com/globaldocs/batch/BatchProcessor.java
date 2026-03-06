package com.globaldocs.batch;

import com.globaldocs.exceptions.DocumentProcessingException;
import com.globaldocs.factories.DocumentProcessingFactory;
import com.globaldocs.models.Document;
import com.globaldocs.processors.DocumentProcessor;

import java.util.List;
import java.util.function.Consumer;

public class BatchProcessor {

    private Consumer<String> logCallback;

    public BatchProcessor(Consumer<String> logCallback) {
        this.logCallback = logCallback;
    }

    public void processLote(List<Document> lote) {
        logCallback.accept("Starting processing of batch with " + lote.size() + " documents...");

        for (Document document : lote) {
            logCallback.accept("--------------------------------------------------");
            logCallback.accept("Evaluating document: " + document.getId() + " - " + document.getType().getDescription()
                    + " (" + document.getCountry() + ")");

            try {
                DocumentProcessingFactory factory = FactoryProvider.getFactory(document.getCountry());
                DocumentProcessor processor = selectProcessor(factory, document);

                logCallback.accept("Starting Validation...");
                processor.validate(document);

                logCallback.accept("Starting Processing...");
                processor.process(document);

                logCallback.accept("Starting Digital Signature...");
                processor.sign(document);

                logCallback.accept("✅ Document " + document.getId() + " processed successfully.");
            } catch (DocumentProcessingException e) {
                logCallback.accept("❌ ERROR processing document " + e.getDocumentId() + ": " + e.getMessage());
            } catch (Exception e) {
                logCallback
                        .accept("❌ UNEXPECTED ERROR processing document " + document.getId() + ": " + e.getMessage());
            }
        }

        logCallback.accept("--------------------------------------------------");
        logCallback.accept("Batch processing finished.");
    }

    private DocumentProcessor selectProcessor(DocumentProcessingFactory factory, Document document) {
        switch (document.getType()) {
            case INVOICE:
                return factory.createInvoiceProcessor();
            case CONTRACT:
                return factory.createContractProcessor();
            case FINANCIAL_REPORT:
                return factory.createFinancialReportProcessor();
            case CERTIFICATE:
                return factory.createCertificateProcessor();
            case TAX_DECLARATION:
                return factory.createTaxDeclarationProcessor();
            default:
                throw new IllegalArgumentException("Tipo de documento no soportado: " + document.getType());
        }
    }
}
