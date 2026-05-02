package com.vishwas.pdffer;

import com.vishwas.pdffer.PDFferTemplates.DefaultpdfTemplate;
import com.vishwas.pdffer.template.PdfTemplate;

import java.util.Map;

public class PdfferProducerBean {

    public byte[] generatePdfDocument(String templateName, Map<String, Object> data) {
        PdfTemplate template = findTemplate(templateName);
        template.setPdfData(data);
        if (template.validate()) {
            template.generate();
            return template.getPdfContent();
        }
        throw new IllegalArgumentException("Invalid template data");
    }

    PdfTemplate findTemplate(String templateName) {
        return new DefaultpdfTemplate();
    }
}
