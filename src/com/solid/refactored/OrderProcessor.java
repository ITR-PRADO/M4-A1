package com.solid.refactored;

import com.solid.refactored.interfaces.*;

/**
 * La clase orquestadora principal, ahora respetando todos los principios SOLID.
 * - SRP: Su única responsabilidad es coordinar el procesamiento de la orden.
 * - OCP: Procesa cualquier objeto IOrder sin necesidad de ser modificada.
 * - LSP: No hay subtipos que alteren el comportamiento. La composición sobre la herencia
 *        permite crear procesadores con distintas capacidades (ej., sin notificador).
 * - ISP: Depende de interfaces pequeñas y cohesivas.
 * - DIP: Depende de abstracciones (interfaces), no de clases concretas.
 */
public class OrderProcessor {
    private final ITaxCalculator taxCalculator;
    private final IDatabase database;
    private final INotificationService notificationService;
    private final IReportGenerator reportGenerator;

    // Inyección de dependencias a través del constructor
    public OrderProcessor(ITaxCalculator taxCalculator, IDatabase database, INotificationService notificationService, IReportGenerator reportGenerator) {
        this.taxCalculator = taxCalculator;
        this.database = database;
        this.notificationService = notificationService;
        this.reportGenerator = reportGenerator;
    }
    
    public void process(IOrder order) {
        // 1. Procesa la lógica específica de la orden
        order.process();
        String orderId = order.getOrderId().toString();
        
        // 2. Delega las responsabilidades a los componentes especializados
        taxCalculator.calculate();
        
        // La lógica condicional se basa en la disponibilidad del componente, no en el tipo de orden
        if (database != null) {
            database.save(orderId);
        }
        
        if (notificationService != null) {
            notificationService.sendConfirmation(orderId);
        }

        if (reportGenerator != null) {
            reportGenerator.generateReport(orderId);
        }
    }
}
