/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registro;
import java.time.LocalDate;
/**
 *
 * @author Duoc
 */
public class Alumno {
    //Atributos
    public String rut_est;
    private String nombre_est;
    private int edad_est;
    private LocalDate fecha_naci;
    
    //Constructores con y sin

    public Alumno(String rut_est, String nombre_est, int edad_est, LocalDate fecha_naci) {
        this.rut_est = rut_est;
        this.nombre_est = nombre_est;
        this.edad_est = edad_est;
        this.fecha_naci = fecha_naci;
    }

    public Alumno() {
    }
    
    //gett y sett

    public String getRut_est() {
        return rut_est;
    }

    public void setRut_est(String rut_est) {
        this.rut_est = rut_est;
    }

    public String getNombre_est() {
        return nombre_est;
    }

    public void setNombre_est(String nombre_est) {
        this.nombre_est = nombre_est;
    }

    public int getEdad_est() {
        return edad_est;
    }

    public void setEdad_est(int edad_est) {
        this.edad_est = edad_est;
    }

    public LocalDate getFecha_naci() {
        return fecha_naci;
    }

    public void setFecha_naci(LocalDate fecha_naci) {
        this.fecha_naci = fecha_naci;
    }
    
    
}
