/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registro;

/**
 *
 * @author Duoc
 */
public class Sede {
    //Atributos
    private int nro_sede;
    private String nombre_sede;
    private String comuna;
    
    //Constructores con y sin

    public Sede(int nro_sede, String nombre_sede, String comuna) {
        this.nro_sede = nro_sede;
        this.nombre_sede = nombre_sede;
        this.comuna = comuna;
    }

    public Sede() {
    }
    
    //Gett y sett

    public int getNro_sede() {
        return nro_sede;
    }

    public void setNro_sede(int nro_sede) {
        this.nro_sede = nro_sede;
    }

    public String getNombre_sede() {
        return nombre_sede;
    }

    public void setNombre_sede(String nombre_sede) {
        this.nombre_sede = nombre_sede;
    }

    public String getComuna() {
        return comuna;
    }

    public void setComuna(String comuna) {
        this.comuna = comuna;
    }
    
}
