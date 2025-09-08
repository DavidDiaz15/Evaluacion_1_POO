/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registro;

/**
 *
 * @author Duoc
 */
public class Asignatura {
    //Atributos
    
    private int cdgo_asignatura;
    private String nombre_asignatura;
    private Alumno nombre_est;
    private Docente nombre_docente;
    private double nota1;
    private double nota2;
    private double nota3;
    
    //Constructores con y sin

    public Asignatura(int cdgo_asignatura, String nombre_asignatura, Alumno nombre_est, Docente nombre_docente, double nota1, double nota2, double nota3) {
        this.cdgo_asignatura = cdgo_asignatura;
        this.nombre_asignatura = nombre_asignatura;
        this.nombre_est = nombre_est;
        this.nombre_docente = nombre_docente;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
    }

    public Asignatura() {
    }
    
    //gett y sett

    public int getCdgo_asignatura() {
        return cdgo_asignatura;
    }

    public void setCdgo_asignatura(int cdgo_asignatura) {
        this.cdgo_asignatura = cdgo_asignatura;
    }

    public String getNombre_asignatura() {
        return nombre_asignatura;
    }

    public void setNombre_asignatura(String nombre_asignatura) {
        this.nombre_asignatura = nombre_asignatura;
    }

    public Alumno getNombre_est() {
        return nombre_est;
    }

    public void setNombre_est(Alumno nombre_est) {
        this.nombre_est = nombre_est;
    }

    public Docente getNombre_docente() {
        return nombre_docente;
    }

    public void setNombre_docente(Docente nombre_docente) {
        this.nombre_docente = nombre_docente;
    }

    public double getNota1() {
        return nota1;
    }

    public void setNota1(double nota1) {
        this.nota1 = nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }

    public double getNota3() {
        return nota3;
    }

    public void setNota3(double nota3) {
        this.nota3 = nota3;
    }
    
    //Metodos
    
    public double calculo_nota_presentacion(){
        return (nota1 * 0.4) + (nota2 * 0.4) + (nota3 * 0.2);
    }
    
    //verificar si se exime o no
    public boolean esta_eximido(){
        return calculo_nota_presentacion() >= 5.5;
    }
    
    //Calcular la nota final del est
    public String calcular_nota_final (double nota_examen){
        double notaPresentacion = calculo_nota_presentacion();
        double notaFinal = (notaPresentacion * 0.7) + (nota_examen * 0.3);
        
        if (notaFinal >= 4.5){
            return "Nota final: " + notaFinal + " -> Aprobado";
        } else {
            return "Nota final: " + notaFinal +  " -> Reprobado";
        }
    }
}
