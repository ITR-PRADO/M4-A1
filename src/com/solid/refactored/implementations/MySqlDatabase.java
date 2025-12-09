package com.solid.refactored.implementations;

import com.solid.refactored.interfaces.IDatabase;

/**
 * Implementación concreta de la base de datos.
 * Gracias a DIP, el resto del sistema solo conoce la interfaz IDatabase.
 */
public class MySqlDatabase implements IDatabase {
    @Override
    public void save(String orderId) {
        System.out.println("Guardando orden " + orderId + " en la base de datos MySQL...");
    }
}
