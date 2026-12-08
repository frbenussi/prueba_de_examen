package com.example.demo;

public class Viaje {
    public static int contadorCodigo = 1;

    private final String codigoViaje;
    private double distanciaKm;
    private int capacidadPasajeros;
    private double tarifaBaseKm;
    private String estado;
    private Conductor conductor;

    public Viaje(double distanciaKm, int capacidadPasajeros, double tarifaBaseKm) {
        this.codigoViaje = generarCodigoViaje();
        this.distanciaKm = distanciaKm;
        this.capacidadPasajeros = capacidadPasajeros;
        this.tarifaBaseKm = tarifaBaseKm;
        this.estado = EstadoViaje.SOLICITADO;
        this.conductor = null;
    }

    private String generarCodigoViaje() {
        int numeroActual = contadorCodigo;
        contadorCodigo = contadorCodigo + 1;

        if(numeroActual < 10) {
            return "VJ-00" + numeroActual;
        }
        if(numeroActual < 100) {
            return "VJ-0" + numeroActual;
        }
        if(numeroActual < 1000) {
            return "VJ-00" + numeroActual;
        }
        return "VJ-0" + numeroActual;
    }
    public double calcularValorEstimado() {
        return this.distanciaKm * this.tarifaBaseKm;
    }
    public String getCodigoViaje() {
        return codigoViaje;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public void setDistanciaKm(double distanciaKm) {
        this.distanciaKm = distanciaKm;
    }

    public int getCapacidadPasajeros() {
        return capacidadPasajeros;
    }

    public void setCapacidadPasajeros(int capacidadPasajeros) {
        this.capacidadPasajeros = capacidadPasajeros;
    }

    public double getTarifaBaseKm() {
        return tarifaBaseKm;
    }

    public void setTarifaBaseKm(double tarifaBaseKm) {
        this.tarifaBaseKm = tarifaBaseKm;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Conductor getConductor() {
        return conductor;
    }

    public void setConductor(Conductor conductor) {
        this.conductor = conductor;
    }
}