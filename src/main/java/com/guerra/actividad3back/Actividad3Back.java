package com.guerra.actividad3back;

import java.util.ArrayList;

/**
 *
 * @author Martín_Guerra
 */
public class Actividad3Back {

    public static void main(String[] args) {
        ArrayList <Estudiante> lista = new ArrayList();
        lista.add(new Estudiante("Martín", 22, "TUP"));
        lista.add(new Estudiante("Pedro", 23, "Ingenieria en sistemas"));
        lista.add(new Estudiante("Lucas", 24, "Lic en Cs de la computación"));
        
        

        Curso curso1 = new Curso("2prog4","Pedro Ramirez",lista);
        System.out.println(curso1);
    }
    
}
