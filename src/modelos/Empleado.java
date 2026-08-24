/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;
public class Empleado extends Persona {

    private String rol;
    private int codigoEmpleado;

    public Empleado(String rol, int codigoEmpleado, String Nombre, String Telefono) {
        super(Nombre, Telefono);
        this.rol = rol;
        this.codigoEmpleado = codigoEmpleado;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public int getCodigoEmpleado() {
        return codigoEmpleado;
    }

    public void setCodigoEmpleado(int codigoEmpleado) {
        this.codigoEmpleado = codigoEmpleado;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("\n*********Informacion Empleado*************");
        super.mostrarInfo();
        System.out.println("Rol: " + rol + " \nCodigo de empleado: " + codigoEmpleado);
    }

}
