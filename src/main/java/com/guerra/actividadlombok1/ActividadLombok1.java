package com.guerra.actividadlombok1;

/**
 *
 * @author Martín_Guerra
 */
public class ActividadLombok1 {

    public static void main(String[] args) {
        Persona p1 = new Persona("Pepe",20);
        Persona p2 = new Persona();
        p2.setNombre("María");
        p2.setEdad(22);
        Persona p3 = new Persona("Juan",24);
        System.out.println("Persona 1:"+p1.getNombre() + " edad: " + p1.getEdad());
        System.out.println("Persona 2:"+p2.getNombre() + " edad: " + p2.getEdad());
        System.out.println("Persona 3:"+p3.getNombre() + " edad: " + p3.getEdad());
    }
}
