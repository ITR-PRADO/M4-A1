package com.solid.refactored.implementations;

import com.solid.refactored.interfaces.ITaxCalculator;

public class DefaultTaxCalculator implements ITaxCalculator {
    @Override
    public void calculate() {
        System.out.println("Calculando impuestos complejos...");
    }
}
