package com.guerra.actividad3back;

import java.util.ArrayList;

/**
 * @author Martín_Guerra
 */
 
public class Curso {
    private String nombre;
    private String profesor;
    private ArrayList<Estudiante> listaDeEstudiantes;

    public Curso() {
    }

    public Curso(String nombre, String profesor, ArrayList<Estudiante> listaDeEstudiantes) {
        this.nombre = nombre;
        this.profesor = profesor;
        this.listaDeEstudiantes = listaDeEstudiantes;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Curso: ").append(nombre).append("\n");
        sb.append("Profesor: ").append(profesor).append("\n");
        sb.append("Cantidad de alumnos: ").append(listaDeEstudiantes.size()).append("\n");
        sb.append("Lista de alumnos:\n");
        for (Estudiante e : listaDeEstudiantes) {
            sb.append(" - ").append(e).append("\n");
        }
        return sb.toString();
    }
}
