package com.solid.refactored.interfaces;

/**
 * Principio de Responsabilidad Única (SRP) y Segregación de Interfaces (ISP):
 * Contrato específico para el envío de notificaciones.
 */
public interface INotificationService {
    void sendConfirmation(String orderId);
}
