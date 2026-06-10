package modelo;

import java.util.ArrayList;

public class Grupo {

    private String nombre;
    private ArrayList<Estudiante> estudiantes = new ArrayList<>();

    public Grupo(String nombre) {
        this.nombre = nombre;
    }

    // Agrega un estudiante al grupo
    public OperationResult agregarEstudiante(Estudiante e) {

        estudiantes.add(e);

        return new OperationResult(
                "Agregado correctamente",
                true,
                e
        );
    }

    // Registra una nota a un estudiante por su ID
    public OperationResult registrarNota(int id, double nota) {

        for (Estudiante e : estudiantes) {

            if (e.getId() == id) {

                e.agregarNota(nota);

                return new OperationResult(
                        "Nota registrada",
                        true,
                        null
                );
            }
        }

        return new OperationResult(
                "No encontrado",
                false,
                null
        );
    }

    // Muestra todos los estudiantes del grupo
    public void mostrar() {

        System.out.println("=== Grupo: " + nombre + " ===");

        for (Estudiante e : estudiantes) {
            e.mostrarInfo();
        }
    }

    // Calcula el porcentaje de estudiantes aprobados
    public double porcentajeAprobados() {

        int aprobados = 0;

        for (Estudiante e : estudiantes) {

            if (e.promedio() >= 70) {
                aprobados++;
            }
        }

        if (estudiantes.isEmpty()) {
            return 0;
        }

        return (aprobados * 100.0) / estudiantes.size();
    }
}