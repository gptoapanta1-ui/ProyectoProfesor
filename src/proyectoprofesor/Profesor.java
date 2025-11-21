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
public class Profesor {
    private int id;
    private String nombre;
    private String apellido;
    private String departamento;

    private ArrayList<Materia> materias = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    // GETTERS Y SETTERS
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public void registrarProfesor(){
        System.out.print("Ingrese ID: ");
        id = sc.nextInt();
        sc.nextLine();

        System.out.print("Ingrese nombre: ");
        nombre = sc.nextLine();

        System.out.print("Ingrese apellido: ");
        apellido = sc.nextLine();

        System.out.print("Ingrese departamento: ");
        departamento = sc.nextLine();

        System.out.println("✅ Profesor registrado con éxito.");
    }

    // ASIGNAR MATERIA
    public void setMateria(Materia materia){
        materias.add(materia);
    }

    
    public void mostrarProfesor(){
        System.out.println("===== DATOS DEL PROFESOR =====");
        System.out.println("ID          : " + id);
        System.out.println("Nombre      : " + nombre);
        System.out.println("Apellido    : " + apellido);
        System.out.println("Departamento: " + departamento);

        if(materias!=null){
            System.out.println("Materias asignadas:");
            for(Materia m : materias){
                m.mostrar();
                System.out.println("-----------------------");
            }
        } else {
            System.out.println("No tiene materias asignadas.");
        }
    }

    
}
