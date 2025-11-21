/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectoprofesor;
import java.util.Scanner;
/**
 *
 * @author Hp
 */
public class ProyectoProfesor {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        Profesor p1 = new Profesor();
        Materia m1 = new Materia();
        Estudiante e1 = new Estudiante();

        boolean continuar = true;
        int op;

          do {
            System.out.println("===== MENU =====");
            System.out.println("1. Registrar Profesor");
            System.out.println("2. Registrar Materia");
            System.out.println("3. Asignar Materia al Profesor");
            System.out.println("4. Mostrar Profesor");
            System.out.println("5. Ingresar Estudiante");
            System.out.println("6. Mostrar Estudiante");
            System.out.println("7. Evaluar Estado del Estudiante");
            System.out.println("8. Salir");
            System.out.print("Seleccione opción: ");
            op = sc.nextInt();
        
            switch (op) {
                case 1:
                    p1.registrarProfesor();
                    break;

                case 2:
                    m1.registrarMateria();
                    break;

                case 3:
                    p1.setMateria(m1);
                    System.out.println("Materia asignada al profesor.");
                    break;

                case 4:
                    p1.mostrarProfesor();
                    break;

                case 5:
                    e1.ingresarEstudiante();
                    break;

                case 6:
                    e1.mostrarEstudiante();
                    break;

                case 7:
                    e1.evaluarEstado();
                    System.out.println("Estado actualizado según la nota.");
                    break;

                case 8:
                    continuar = false;
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción no válida");
            }

        } while (continuar);
    }
}

    

