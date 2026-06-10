package app;

import modelo.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Crear asignatura y grupo
        Asignatura asignatura =
                new Asignatura("Programacion Orientada a Objetos");

        Grupo grupo = new Grupo("Grupo A");

        asignatura.agregarGrupo(grupo);

        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Agregar estudiante");
            System.out.println("2. Registrar nota");
            System.out.println("3. Mostrar listado");
            System.out.println("4. Porcentaje aprobados");
            System.out.println("5. Mostrar asignatura");
            System.out.println("6. Salir");

            System.out.print("Seleccione una opcion: ");

            int op = sc.nextInt();
            sc.nextLine();

            switch (op) {

                case 1:

                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.println("Tipo de estudiante:");
                    System.out.println("1. Presencial");
                    System.out.println("2. Distancia");
                    System.out.print("Seleccione: ");

                    int tipo = sc.nextInt();
                    sc.nextLine();

                    Estudiante estudiante;

                    if (tipo == 1) {
                        estudiante = new EstudiantePresencial(id, nombre);
                    } else {
                        estudiante = new EstudianteDistancia(id, nombre);
                    }

                    System.out.println(
                            grupo.agregarEstudiante(estudiante).message
                    );

                    break;

                case 2:

                    System.out.print("ID del estudiante: ");
                    int idEst = sc.nextInt();

                    System.out.print("Nota: ");
                    double nota = sc.nextDouble();

                    System.out.println(
                            grupo.registrarNota(idEst, nota).message
                    );

                    break;

                case 3:

                    grupo.mostrar();

                    break;

                case 4:

                    System.out.printf(
                            "Porcentaje de aprobados: %.2f%%\n",
                            grupo.porcentajeAprobados()
                    );

                    break;

                case 5:

                    asignatura.mostrarInfo();

                    break;

                case 6:

                    sc.close();

                    System.out.println("Programa finalizado.");

                    return;

                default:

                    System.out.println("Opcion no valida.");
            }
        }
    }
}