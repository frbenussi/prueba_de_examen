package com.example.demo;

import java.lang.ref.SoftReference;
import java.util.ArrayList;

public class EstadoViaje {
    public static final String SOLICITADO = "SOLICITADO";
    public static final String EN_CURSO = "EN_CURSO";
    public static final String FINALIZADO = "FINALIZADO";
    public static final String CANCELADO = "CANCELADO";

    public static ArrayList<String> obtenerEstadosOrdenados(){
        ArrayList<String> estados = new ArrayList<>();
        estados.add(SOLICITADO);
        estados.add(EN_CURSO);
        estados.add(FINALIZADO);
        estados.add(CANCELADO);
        return estados;
    }
}