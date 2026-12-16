package com.example.preullum;

import java.util.Locale;

public class PreuHora {
    private int hora;
    private double precio;

    public PreuHora(int hora, double precio) {
        this.hora = hora;
        this.precio = precio;
    }

    public int getHora() {
        return hora;
    }

    public void setHora(int hora) {
        this.hora = hora;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public double getPrecioKwh() {
        return precio / 1000.0;
    }

    public String getFranja() {
        return String.format(Locale.getDefault(), "%02d:00 - %02d:00", hora, (hora + 1) % 24);
    }

    @Override
    public String toString() {
        return getFranja() + "  " + String.format(Locale.getDefault(), "%.4f €/kWh", getPrecioKwh());
    }
}