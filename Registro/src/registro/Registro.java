/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package registro;
import java.util.Scanner;
import java.time.LocalDate;

/**
 *
 * @author Duoc
 */
public class Registro {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //Iniciar Scanne
        Scanner sc = new Scanner(System.in);
        
        //objetos
        Alumno alumno = new Alumno();
        Docente docente = new Docente();
        Sede sede = new Sede();
        Asignatura asignatura = new Asignatura();
        
        //Variables para als desiciones
        boolean alumnoRegistrado = false;
        boolean docenteRegistrado = false;
        boolean asignaturaRegistrado = false;
        int opc;
        
        do{
            //Menu
            System.out.println("=== SISTEMA DE REGISTRO ===");
            System.out.println("1. Ingresar estudiante");
            System.out.println("2. Ingresar docente");
            System.out.println("3. Ingresar asignatura");
            System.out.println("4. Calcular resultado");
            System.out.println("5. Mostrar notas");
            System.out.println("6. Buscar estudiante");
            System.out.println("7. Salir");
            System.out.print("Seleccione una opcion: ");
            opc = sc.nextInt();
            sc.nextLine();
            
            try {
                switch (opc){
                    case 1:
                        System.out.print("Ingrese RUT del estudiante: ");
                        String rut_estudiante = sc.nextLine();
                        alumno.setRut_est(rut_estudiante);
                        
                        System.out.print("Ingrese el nombre del estudiante: ");
                        String nombre_estu = sc.nextLine();
                        alumno.setNombre_est(nombre_estu);
                        
                        System.out.print("Ingrese la edad del estudiante: ");
                        int edad_estudiante = sc.nextInt();
                        alumno.setEdad_est(edad_estudiante);
                        sc.nextLine();
                        
                        System.out.print("Ingrese la fecha de nacimiento del estudiante (AAAA-MM-DD): ");
                        String fechaTexto = sc.nextLine();
                        LocalDate nacimiento_estudiante = LocalDate.parse(fechaTexto);
                        alumno.setFecha_naci(nacimiento_estudiante);
                        alumnoRegistrado = true;
                        System.out.println("Estudiante registrado con exito!");
                        break;
                        
                    case 2:
                        System.out.print("Ingrese el RUT del profesor: ");
                        String rut_docente = sc.nextLine();
                        docente.setRut_docen(rut_docente);
                        
                        System.out.print("Ingrese el numero del docente: ");
                        int num_docente = sc.nextInt();
                        docente.setNro_docente(num_docente);
                        sc.nextLine();
                        
                        System.out.print("Ingrese el nombre del docente: ");
                        String nom_docente = sc.nextLine();
                        docente.setNombre_docente(nom_docente);
                        
                        System.out.print("Ingrese la fecha de ingreso del docente (AAAA-MM-DD): ");
                        String fechaTexto1 = sc.nextLine();
                        LocalDate ingreso_docente = LocalDate.parse(fechaTexto1);
                        docente.setFecha_ingreso(ingreso_docente);
                        
                        System.out.print("Ingrese la sede del docente: ");
                        String sede_docente = sc.nextLine();
                        sede.setNombre_sede(sede_docente);
                        
                        System.out.print("Ingrese la comuna de la sede: ");
                        String comuna_sede = sc.nextLine();
                        sede.setComuna(comuna_sede);
                        
                        System.out.print("Ingrese el numero de la sede: ");
                        int nro_sede = sc.nextInt();
                        sede.setNro_sede(nro_sede);
                        docenteRegistrado = true;
                        sc.nextLine();
                        System.out.println("DOCENTE REGISTRADO CON EXITO!");
                        break;
                    case 3:
                        if (alumnoRegistrado == false || docenteRegistrado == false){
                            System.out.println("Se debe registrar primero un estudiante y un docente!");
                        }else{
                            System.out.println("--- Ingreso de la asignatura ---");
                                System.out.print("Codigo: ");
                                int cod = sc.nextInt();
                                asignatura.setCdgo_asignatura(cod);
                                
                                System.out.print("Nombre: ");
                                String nombre_asig = sc.nextLine();
                                asignatura.setNombre_asignatura(nombre_asig);
                                
                                System.out.print("Nota 1 (X,Y): ");
                                double n1 = sc.nextDouble();
                                asignatura.setNota1(n1);
                                
                                System.out.print("Nota 2 (X,Y): ");
                                double n2 = sc.nextDouble();
                                asignatura.setNota1(n2);
                                
                                System.out.print("Nota 3 (X,Y): ");
                                double n3 = sc.nextDouble();
                                asignatura.setNota1(n3);
                                asignatura.setNombre_est(alumno);
                                asignatura.setNombre_docente(docente);
                                asignaturaRegistrado = true;
                                sc.nextLine();
                                break;
                                
                            
                        }
                    
                    case 4:
                        if (asignaturaRegistrado == false){
                            System.out.println("Debes registrar una asignatura minimo!");
                            
                        } else{
                            double notaPres = asignatura.calculo_nota_presentacion();
                                System.out.println("Nota de presentacion: " + notaPres);
                                
                                if (asignatura.esta_eximido()){
                                    System.out.println("El estudiante esta EXIMIDO!");
                                    
                                }else{
                                    System.out.print("Ingrese la nota del examen: ");
                                    double examen = sc.nextDouble();
                                    System.out.println(asignatura.calcular_nota_final(examen));
                                    sc.nextLine();
                                }
                        }
                        break;
                    
                    case 5:
                        if (asignaturaRegistrado == false){
                            System.out.println("No se han registrado notas!");
                            
                        }else{
                            System.out.print("Notas registradas del alumno: " + asignatura.getNombre_est());
                            System.out.print("Nota 1: " + asignatura.getNota1());
                            System.out.print("Nota 2: " + asignatura.getNota2());
                            System.out.print("Nota 3: " + asignatura.getNota3());
                            break;
                        }
                    
                    case 6:
                        if (alumnoRegistrado == false){
                            System.out.println("No se han registrado alumnos!");
                            
                        }else{
                            System.out.print("Ingrese el nombre del alumno a buscar: ");
                            String busc = sc.nextLine();
                             
                            if (alumno.getNombre_est().contains(busc)){
                                System.out.println("--- Estudiante encontrado!---");
                                System.out.println("RUT: " + alumno.getRut_est());
                                System.out.println("Nombre: " + alumno.getNombre_est());
                                System.out.println("Edad: " + alumno.getEdad_est());
                                System.out.println("Fecha nacimiento: " + alumno.getFecha_naci());
                            
                            }else{
                                System.out.println("Estudiante NO encontrado!");
                            }    
                            
                        }
                        break;
                    
                    case 7:
                        break;
                    
                }
            }catch (Exception e){
                System.out.println("Error");
                }
        } while (opc != 7);
                }
    }

