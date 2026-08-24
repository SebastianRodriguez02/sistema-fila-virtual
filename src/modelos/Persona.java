/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;
public class Persona {

    private String nombre;
    private String telefono;

    public Persona(String Nombre, String Telefono) {

        this.nombre = Nombre;
        this.telefono = Telefono;

    }

    public String getNombre() {

        return nombre;
    }

    public void setNombre(String Nombre) {
        this.nombre = Nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String Telefono) {

        this.telefono = Telefono;
    }
    
    public void mostrarInfo(){
        System.out.println("Nombre: "+nombre+"\nTelefono: "+telefono);
    }

}
