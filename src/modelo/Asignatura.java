package modelo;

import java.util.ArrayList;

public class Asignatura {

    private String nombre;
    private ArrayList<Grupo> grupos = new ArrayList<>();

    // Constructor
    public Asignatura(String nombre) {
        this.nombre = nombre;
    }

    // Agrega un grupo a la asignatura
    public void agregarGrupo(Grupo g) {
        grupos.add(g);
    }

    // Devuelve el primer grupo registrado
    public Grupo getGrupo() {
        return grupos.get(0);
    }

    // Devuelve el nombre de la asignatura
    public String getNombre() {
        return nombre;
    }

    // Muestra información de la asignatura
    public void mostrarInfo() {
        System.out.println("Asignatura: " + nombre);
        System.out.println("Cantidad de grupos: " + grupos.size());
    }
}