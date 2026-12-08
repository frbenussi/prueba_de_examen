package com.example.demo;

public class Conductor {
    public static final int max_viajes=3;

    private String rut;
    private String nombre;
    private String licenciaConducir;
    private double calificacionPromedio;
    private int viajesAsignados;
    private int telefono;

    public Conductor(String rut, String nombre, int telefono, String licenciaConducir, double calificacionPromedio, int viajesAsignados) {
        this.rut = rut;
        this.nombre = nombre;
        this.telefono = telefono;
        this.licenciaConducir = licenciaConducir;
        this.calificacionPromedio = calificacionPromedio;
        this.viajesAsignados = 0;
    }

    public boolean puedeAceptarViajes(){
        return viajesAsignados < max_viajes;
    }
    public boolean agregarViaje(){
        if(puedeAceptarViajes()){
            this.viajesAsignados = this.viajesAsignados + 1;
            return true;
        }
        return false;
    }
    public void liberarViaje(){
        if(this.viajesAsignados >0){
            this.viajesAsignados = this.viajesAsignados - 1;
        }
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getLicenciaConducir() {
        return licenciaConducir;
    }

    public void setLicenciaConducir(String licenciaConducir) {
        this.licenciaConducir = licenciaConducir;
    }

    public double getCalificacionPromedio() {
        return calificacionPromedio;
    }

    public void setCalificacionPromedio(double calificacionPromedio) {
        this.calificacionPromedio = calificacionPromedio;
    }

    public int getViajesAsignados() {
        return viajesAsignados;
    }

    public void setViajesAsignados(int viajesAsignados) {
        this.viajesAsignados = viajesAsignados;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }
}