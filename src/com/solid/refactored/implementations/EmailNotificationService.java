package com.solid.refactored.implementations;

import com.solid.refactored.interfaces.INotificationService;

public class EmailNotificationService implements INotificationService {
    @Override
    public void sendConfirmation(String orderId) {
        System.out.println("Enviando correo de confirmación para la orden " + orderId + "...");
    }
}
