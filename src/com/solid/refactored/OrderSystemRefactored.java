package com.solid.refactored;

import com.solid.refactored.implementations.*;
import com.solid.refactored.interfaces.*;
import com.solid.refactored.model.*;

/**
 * Punto de entrada para demostrar el sistema refactorizado.
 */
public class OrderSystemRefactored {

    public static void main(String[] args) {
        // --- Composición de Dependencias (Dependency Injection manual) ---
        // Aquí es donde "cableamos" nuestra aplicación.
        // Podríamos cambiar fácilmente a Postgres, a un notificador por SMS, etc.
        IDatabase database = new MySqlDatabase();
        ITaxCalculator taxCalculator = new DefaultTaxCalculator();
        INotificationService notificationService = new EmailNotificationService();
        IReportGenerator reportGenerator = new PdfReportGenerator();

        // Creamos el procesador con todas sus dependencias.
        OrderProcessor fullProcessor = new OrderProcessor(taxCalculator, database, notificationService, reportGenerator);
        
        System.out.println("--- Procesando una orden Estándar ---");
        IOrder standardOrder = new StandardOrder();
        fullProcessor.process(standardOrder);
        
        System.out.println("\n--- Procesando una orden Express ---");
        IOrder expressOrder = new ExpressOrder();
        fullProcessor.process(expressOrder);

        System.out.println("\n--- Demostrando OCP: Procesando una nueva orden Internacional sin cambiar el procesador ---");
        IOrder internationalOrder = new InternationalOrder();
        fullProcessor.process(internationalOrder);
        
        System.out.println("\n--- Demostrando LSP/ISP: Procesador de solo lectura (sin guardado) ---");
        // Este procesador no puede guardar. No necesitamos una subclase que lance excepciones.
        // Simplemente lo construimos sin la dependencia de la base de datos.
        OrderProcessor readOnlyProcessor = new OrderProcessor(taxCalculator, null, notificationService, null);
        
        IOrder anotherStandardOrder = new StandardOrder();
        System.out.println("Procesando orden estándar en modo solo lectura...");
        readOnlyProcessor.process(anotherStandardOrder); // Se ejecuta sin errores
        
        System.out.println("\nRefactorización completada. El diseño ahora es flexible y mantenible.");
    }
}
