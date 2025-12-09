package com.solid.refactored.interfaces;

import java.util.UUID;

/**
 * Principio de Abierto/Cerrado (OCP):
 * Abstracción para un tipo de orden. El sistema puede procesar cualquier clase
 * que implemente esta interfaz, permitiendo añadir nuevos tipos de orden
 * sin modificar el procesador principal.
 */
public interface IOrder {
    UUID getOrderId();
    void process();
}
