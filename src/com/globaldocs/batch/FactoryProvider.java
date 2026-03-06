package com.globaldocs.batch;

import com.globaldocs.factories.*;
import com.globaldocs.models.Country;

public class FactoryProvider {
    public static DocumentProcessingFactory getFactory(Country country) {
        switch (country) {
            case COLOMBIA:
                return new ColombiaDocumentFactory();
            case MEXICO:
                return new MexicoDocumentFactory();
            case ARGENTINA:
                return new ArgentinaDocumentFactory();
            case CHILE:
                return new ChileDocumentFactory();
            default:
                throw new IllegalArgumentException("Country not supported: " + country);
        }
    }
}
