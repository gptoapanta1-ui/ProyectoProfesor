/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoprofesor;
import java.util.Scanner;

/**
 *
 * @author Hp
 */
public class Materia {
    private String NRC;
    private String nombre;
    private int horas;
    private String carrera;

    Scanner sc = new Scanner(System.in);

    // GETTERS Y SETTERS
    public String getNRC() {
        return NRC;
    }

    public void setNRC(String NRC) {
        this.NRC = NRC;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    // MÉTODO REGISTRAR
    public void registrarMateria(){
        System.out.print("Ingrese NRC: ");
        NRC = sc.nextLine();

        System.out.print("Ingrese nombre de la materia: ");
        nombre = sc.nextLine();

        System.out.print("Ingrese horas: ");
        horas = sc.nextInt();
        sc.nextLine();

        System.out.print("Ingrese carrera: ");
        carrera = sc.nextLine();

        System.out.println("✅ Materia registrada con éxito.");
    }

    // MOSTRAR
    public void mostrar(){
        System.out.println("----- DATOS DE LA MATERIA -----");
        System.out.println("NRC    : " + NRC);
        System.out.println("Nombre : " + nombre);
        System.out.println("Horas  : " + horas);
        System.out.println("Carrera: " + carrera);
    }
}
