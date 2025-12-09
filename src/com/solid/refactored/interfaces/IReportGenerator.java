package com.solid.refactored.interfaces;

/**
 * Principio de Responsabilidad Única (SRP) y Segregación de Interfaces (ISP):
 * Contrato específico para la generación de informes.
 */
public interface IReportGenerator {
    void generateReport(String orderId);
}
