package com.solid.refactored.implementations;

import com.solid.refactored.interfaces.IReportGenerator;

public class PdfReportGenerator implements IReportGenerator {
    @Override
    public void generateReport(String orderId) {
        System.out.println("Generando reporte en PDF para la orden " + orderId + "...");
    }
}
