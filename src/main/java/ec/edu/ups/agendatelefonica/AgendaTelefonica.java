/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.ups.agendatelefonica;

import ec.edu.ups.agendatelefonica.clases.OperadoraTelefonica;
import ec.edu.ups.agendatelefonica.clases.Persona;
import ec.edu.ups.agendatelefonica.clases.Telefono;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Date;

/**
 *
 * @author LAB_04
 */
public class AgendaTelefonica {
    
    public static void main(String [] args){
                
        // Manejo de listas en java
        ArrayList<OperadoraTelefonica> operadoras = new ArrayList();
        ArrayList<Persona> contactos = new ArrayList();
        Scanner entrada = new Scanner(System.in);
        
        int opcion;
        do{
            System.out.println("\n=== Menu: Agenda Telefonica ===");
            System.out.println("1. Registrar Contactos. ");
            System.out.println("2. Registrar Operadoras. ");
            System.out.println("3. Registrar Telefonos. (No implementar) ");
            System.out.println("Seleccione una opcion: ");
            opcion = entrada.nextInt();
            
            if (opcion == 1) {
                String continuar = "S";
                do {
                    System.out.println("\n--- Registrar Contacto: ---");
                    
                    System.out.println("Ingrese la cedula: ");
                    String cedula = entrada.next();
                    System.out.println("Ingrese el nombre: ");
                    String nombre = entrada.next();
                    
                    Persona persona = new Persona();
                    persona.setCedula(cedula);
                    persona.setNombre(nombre);
                    contactos.add(persona);
                    
                    System.out.println("Contacto registrado correctamente.");
                    System.out.println("¿Desea registrar otro contacto? (S/N): ");
                    continuar = entrada.next();                 
                } while (continuar.equalsIgnoreCase("S"));
                
                System.out.println("\n--- Contactos registrados ---");
                for (Persona p : contactos){
                    System.out.println("Cedula: " + p.getCedula() + " Nombre: " + p.getNombre());
                }
            } else if (opcion == 2){
                String continuarOp = "S";
                do{
                    System.out.println("\n--- Registrar Operadora ---");
                    System.out.println("Ingrese el codigo de la Operadora: ");
                    int codigo = entrada.nextInt();
                    System.out.println("Ingrese el nombre de la Operadora: ");
                    String nombreOp = entrada.next();
                    
                    OperadoraTelefonica operadora = new OperadoraTelefonica();
                    operadora.setCodigo(codigo);
                    operadora.setNombre(nombreOp);
                    operadoras.add(operadora);
                    
                    System.out.println("Operadora registrada correctamente.");
                    System.out.println("¿Desea registrar otra operadora? (S/N): ");
                    continuarOp = entrada.next();
                               
                } while (continuarOp.equalsIgnoreCase("S"));
                System.out.println("\\n--- Operadoras registradas ---");
                for (OperadoraTelefonica op : operadoras){
                    System.out.println("Codigo: " + op.getCodigo() + " Nombre: " + op.getNombre());
                }
            } else if (opcion == 3){
                System.out.println("\nALERTA: Registro de telefonos en desarrollo.");
            } else if (opcion == 4){
                System.out.println("\nSaliendo del Menu de Agenda Telefonica.");
            } else {
                System.out.println("\nERROR: Opcion no valida. Intente de nuevo.");
            }
        } while (opcion != 4);
        entrada.close();
    }
}
        /* ArrayList <OperadoraTelefonica> operadoras = new ArrayList();
        Scanner entrada =  new Scanner(System.in);
        String continuar = "N";
        
        do{
            System.out.println("Ingresa el codigo de la operadora: ");
            int codigo = entrada.nextInt();
            System.out.println("Ingresa el nombre de la operadora: ");
            String nombre = entrada.next();
            
            OperadoraTelefonica operadora = new OperadoraTelefonica();
            operadora.setCodigo(codigo);
            operadora.setNombre(nombre);
            operadoras.add(operadora);
            
            System.out.println("¿Desea ingresar otra operadora? (S/N");
            continuar = entrada.next();
        } while(continuar.equalsIgnoreCase("S"));          
        
        for(OperadoraTelefonica operadorita : operadoras){
            System.out.println(operadorita);            
        } */
        
        // Mostrar en consola todos los datos de los atributos de un objeto de tipo Telefono.
        /*System.out.println(" === Datos del Telefono: === ");
        System.out.println("Numero: " + telefonoUno.getNumero());
        System.out.println("Tipo: " + telefonoUno.getTipo());
        
        System.out.println(" === Persona === ");
        System.out.println("Cedula: " + telefonoUno.getUnaPersona().getCedula());
        System.out.println("Nombre: " + telefonoUno.getUnaPersona().getNombre());
        System.out.println("Fecha Nacimiento: " + telefonoUno.getUnaPersona().getFechaNacimiento());
        
        System.out.println(" === Operadora === ");
        System.out.println("Codigo: " + telefonoUno.getUnaOperadora().getCodigo());
        System.out.println("Nombre: " + telefonoUno.getUnaOperadora().getNombre());*/
        
        // Polimorfismo: modificar codigo de mi clase padre, desde la clase subordinada
        // Object: clase de las que todas heredan datos        
        // ToString: transforma los numeros en cadena de texto
        
        /* Menu 
        1. Registrar Datos personales (Implementar, nombre, cedula, dia de nac, mes y año, desea ingresar mas datos?)
        2. Registrar Operadoras (Implementar)
        3. Registrar Telefonos (no implementar)
        4. Salir
        
        Subir a GitHub 
        */


