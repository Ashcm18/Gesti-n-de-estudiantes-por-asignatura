package modelo;

import java.util.ArrayList;

public class Estudiante extends Persona {

    private String tipo;
    private ArrayList<Double> notas = new ArrayList<>();

    public Estudiante(int id, String nombre, String tipo) {
        super(id, nombre);
        this.tipo = tipo;
    }

    public void agregarNota(double nota) {
        notas.add(nota);
    }

    public String getTipo() {
        return tipo;
    }

    public double promedio() {

        double suma = 0;

        for (double n : notas) {
            suma += n;
        }

        return notas.isEmpty() ? 0 : suma / notas.size();
    }

    @Override
    public void mostrarInfo() {

        System.out.println(
                id + " - "
                + nombre + " - "
                + tipo + " - Promedio: "
                + promedio()
        );
    }
}