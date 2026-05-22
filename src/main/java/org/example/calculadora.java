package org.example;

public class calculadora {

    private double num1;
    private double num2;

    public calculadora(double num1, double num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    public double suma() {
        return num1 + num2;
    }

    public double restar() {
        return num1 - num2;
    }

    public double multiplicacion() {
        return num1 * num2;
    }

}
