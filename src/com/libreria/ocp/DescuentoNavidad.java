package com.libreria.ocp;

public class DescuentoNavidad implements IDescuento {
    @Override
    public double aplicar(double precio) { return precio * 0.80; }
}
