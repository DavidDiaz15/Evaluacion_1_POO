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
public class Docente {
    //Atributos
    private String rut_docen;
    private int nro_docente;
    private String nombre_docente;
    private LocalDate fecha_ingreso;
    private String sede;
    
    //Constructores con y sin

    public Docente(String rut_docen, int nro_docente, String nombre_docente, LocalDate fecha_ingreso, String sede) {
        this.rut_docen = rut_docen;
        this.nro_docente = nro_docente;
        this.nombre_docente = nombre_docente;
        this.fecha_ingreso = fecha_ingreso;
        this.sede = sede;
    }

    public Docente() {
    }
    
    //gett y sett

    public String getRut_docen() {
        return rut_docen;
    }

    public void setRut_docen(String rut_docen) {
        this.rut_docen = rut_docen;
    }

    public int getNro_docente() {
        return nro_docente;
    }

    public void setNro_docente(int nro_docente) {
        this.nro_docente = nro_docente;
    }

    public String getNombre_docente() {
        return nombre_docente;
    }

    public void setNombre_docente(String nombre_docente) {
        this.nombre_docente = nombre_docente;
    }

    public LocalDate getFecha_ingreso() {
        return fecha_ingreso;
    }

    public void setFecha_ingreso(LocalDate fecha_ingreso) {
        this.fecha_ingreso = fecha_ingreso;
    }

    public String getSede() {
        return sede;
    }

    public void setSede(String sede) {
        this.sede = sede;
    }
    
}
