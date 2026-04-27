/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.agendatelefonica.clases;

/**
 *
 * @author LAB_04
 */
public class OperadoraTelefonica {
    private int codigo; // codigo usado para que se diferencie de los demás, siempre deben estar en clases
    private String nombre;       
 
    public OperadoraTelefonica(int codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public OperadoraTelefonica() {
    }    

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    @Override
    public String toString(){
        String resultado = "Datos de la Operadora Telefonica: \n";
        resultado += "Datos del Codigo: " + codigo + "\n";
        resultado += "Nombre de la Operadora Telefonica: " + nombre + "\n";
        return resultado;
        
    }  
}
