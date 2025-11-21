/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoprofesor;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author Hp
 */
public class Estudiante {
    private String nombre;
    private String id;
    private double nota;
    private String estado;
    private ArrayList<Estudiante> estudiantes = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    
    
public void ingresarEstudiante() {
        System.out.print("Ingrese nombre del estudiante: ");
        nombre = sc.nextLine();
        System.out.print("Ingrese ID del estudiante: ");
        id = sc.nextLine();
        System.out.print("Ingrese nota: ");
        nota = sc.nextDouble();
        sc.nextLine();
        System.out.print("Ingrese estado: ");
        estado = sc.nextLine();
    }
public void mostrarEstudiante() {
        System.out.println("----- DATOS DEL ESTUDIANTE -----");
        System.out.println("Nombre: " + nombre);
        System.out.println("ID: " + id);
        System.out.println("Nota: " + nota);
        System.out.println("Estado: " + estado);
    }
public void evaluarEstado() {
        if (nota >= 14) {
            estado = "Aprobado";
        } else {
            estado = "Reprobado";
        }
    }
public void agregarEstudiante(Estudiante estudiante){
    estudiantes.add(estudiante);
}
       
}
