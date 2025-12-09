package com.solid.refactored.model;

import com.solid.refactored.interfaces.IOrder;
import java.util.UUID;

public class ExpressOrder implements IOrder {
    private final UUID orderId = UUID.randomUUID();

    @Override
    public UUID getOrderId() {
        return orderId;
    }

    @Override
    public void process() {
        System.out.println("Procesando orden express " + orderId);
        // Lógica adicional para express...
        System.out.println("¡Aplicando recargo de urgencia!");
    }
}
