/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author VICTUS
 */
public class Cliente {
    

    private String nombre;
    private String fechaNacimiento;
    private String profesion;
    private double promedio;

    public Cliente(String nombre, String fechaNacimiento,
                   String profesion, double promedio) {

        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.profesion = profesion;
        this.promedio = promedio;
    }

    public String getNombre() {
        return nombre;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public String getProfesion() {
        return profesion;
    }

    public double getPromedio() {
        return promedio;
    }
}

