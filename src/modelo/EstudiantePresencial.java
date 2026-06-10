package modelo;

public class EstudiantePresencial extends Estudiante {

    public EstudiantePresencial(int id, String nombre) {
        super(id, nombre, "Presencial");
    }

    @Override
    public void mostrarInfo() {
        System.out.println(
                "Presencial -> "
                + getId()
                + " - "
                + getNombre()
                + " - Promedio: "
                + promedio()
        );
    }
}