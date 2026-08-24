/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;
public class Restaurante {

    private Cliente cliente;
    private Turno turno;
    private Mesa mesa;
    private String sedeUbicacion;

    public Restaurante(Cliente cliente, Turno turno, Mesa mesa, String sedeUbicacion) {
        this.cliente = cliente;
        this.turno = turno;
        this.mesa = mesa;
        this.sedeUbicacion = sedeUbicacion;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Turno getTurno() {
        return turno;
    }

    public void setTurno(Turno turno) {
        this.turno = turno;
    }

    public Mesa getMesa() {
        return mesa;
    }

    public void setMesa(Mesa mesa) {
        this.mesa = mesa;
    }

    public String getSedeUbicacion() {
        return sedeUbicacion;
    }

    public void setSedeUbicacion(String sedeUbicacion) {
        this.sedeUbicacion = sedeUbicacion;
    }

}
