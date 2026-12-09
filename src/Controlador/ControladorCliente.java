/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import modelo.Cliente;
/**
 *
 * @author VICTUS
 */
public class ControladorCliente {
    

    private String nombres[] = new String[100];
    private String fechas[] = new String[100];
    private String profesiones[] = new String[100];
    private double promedios[] = new double[100];

    private int contador = 0;

    public void guardarCliente(Cliente cliente) {

        if (contador < 100) {

            nombres[contador] = cliente.getNombre();
            fechas[contador] = cliente.getFechaNacimiento();
            profesiones[contador] = cliente.getProfesion();
            promedios[contador] = cliente.getPromedio();

            contador++;
        }
    }

    public int getContador() {
        return contador;
    }
}

