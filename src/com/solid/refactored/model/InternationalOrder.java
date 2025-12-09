package com.solid.refactored.model;

import com.solid.refactored.interfaces.IOrder;
import java.util.UUID;

/**
 * Principio de Abierto/Cerrado (OCP):
 * Añadir esta clase no requiere modificar ninguna otra clase existente.
 * El sistema la soporta automáticamente porque implementa IOrder.
 */
public class InternationalOrder implements IOrder {
    private final UUID orderId = UUID.randomUUID();

    @Override
    public UUID getOrderId() {
        return orderId;
    }

    @Override
    public void process() {
        System.out.println("Procesando orden internacional " + orderId);
        System.out.println("Calculando tarifas de aduana...");
    }
}
