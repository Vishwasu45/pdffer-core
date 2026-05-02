package com.vishwas.pdffer.PDFferTemplates;

import com.vishwas.pdffer.template.PdfTemplate;

import java.util.Map;

public class DefaultpdfTemplate implements PdfTemplate {
    @Override
    public Map<String, Object> getPdfData() {
        return Map.of();
    }

    @Override
    public void setPdfData(Map<String, Object> data) {

    }

    @Override
    public boolean validate() {
        return false;
    }

    @Override
    public void generate() {

    }

    @Override
    public byte[] getPdfContent() {
        return new byte[0];
    }
}
