/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;
public class Cliente extends Persona {

    private int cantidadAcompanantes;

    public Cliente(String Nombre, String Telefono, int cantidadAcompanantes) {
        super(Nombre, Telefono);
        this.cantidadAcompanantes = cantidadAcompanantes;
    }

    public int getCantidadAcompanantes() {
        return cantidadAcompanantes;
    }

    public void setCantidadAcompanante(int cantidadAcompanantes) {
        this.cantidadAcompanantes = cantidadAcompanantes;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("*****Informacion Cliente******");
        super.mostrarInfo();
        System.out.println("Cantidad de Acompanantes: " + cantidadAcompanantes);
    }

}
