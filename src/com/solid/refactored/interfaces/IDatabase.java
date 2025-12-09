package com.solid.refactored.interfaces;

/**
 * Principio de Inversión de Dependencia (DIP):
 * Abstracción para la persistencia. El código de alto nivel dependerá de esta interfaz,
 * no de una implementación concreta de base de datos.
 */
public interface IDatabase {
    void save(String orderId);
}
