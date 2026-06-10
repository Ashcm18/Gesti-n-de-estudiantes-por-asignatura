package modelo;

public class EstudianteDistancia extends Estudiante {

    public EstudianteDistancia(int id, String nombre) {
        super(id, nombre, "Distancia");
    }

    @Override
    public void mostrarInfo() {
        System.out.println(
                "Distancia -> "
                + getId()
                + " - "
                + getNombre()
                + " - Promedio: "
                + promedio()
        );
    }
}