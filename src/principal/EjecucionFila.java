/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package principal;
import java.util.Scanner;

public class EjecucionFila {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner objScanner = new Scanner(System.in);
        String nombre = "";
        String telefono = "";
        int acompanantes = 0;
        boolean datoValido = false;

        while (nombre.isEmpty()) {
            System.out.println("Ingrese su nombre para realizar la reserva");
            nombre = objScanner.nextLine();

            if (nombre.isEmpty()) {
                System.out.println("Error, El nombre no puede estar vacio");

            }

        }

        while (telefono.isEmpty()) {
            System.out.println("Ingrese su numero de telefono");
            telefono = objScanner.nextLine();
            if (telefono.isEmpty()) {
                System.out.println("Error, El telefono no puede estar vacio");
            }
        }
        while (!datoValido) {

            try {

                System.out.println("Ingrese la cantidad de acompañantes");
                acompanantes = objScanner.nextInt();
                datoValido = true;

            } catch (Exception e) {
                System.out.println("Error, Por favor, ingrese un numero valido y no letras");
                objScanner.nextLine();
            }

        }
        modelos.Cliente nuevoCliente = new modelos.Cliente(nombre, telefono, acompanantes);
        nuevoCliente.mostrarInfo();

        modelos.Turno turnoAsignado = new modelos.Turno(1, "En espera", 15);
        modelos.Mesa miMesa = new modelos.Mesa(12, acompanantes, "Reservada");
        modelos.Restaurante miRestaurante = new modelos.Restaurante(nuevoCliente, turnoAsignado, miMesa, "Sede Norte");
        
        modelos.Empleado miEmpleado = new modelos.Empleado("Empleado", 32131, "Juan", "24232");
        miEmpleado.mostrarInfo();

        System.out.println("\n--- TICKET DE RESERVA ---");
        System.out.println("Sede: " + miRestaurante.getSedeUbicacion());
        System.out.println("Mesa asignada: " + miRestaurante.getMesa().getNumeroMesa());
        System.out.println("Posicion en fila: " + miRestaurante.getTurno().getNumeroPosicion());
        System.out.println("Estado del turno: " + miRestaurante.getTurno().getEstado());
        System.out.println("Tiempo de espera: " + miRestaurante.getTurno().getTemporizador() + " minutos");
        System.out.println("Capacidad de la mesa: " + miRestaurante.getMesa().getCapacidad());
        System.out.println("Estado de la mesa: " + miRestaurante.getMesa().getEstado());
        System.out.println("Atendido por: " + miEmpleado.getNombre());
        System.out.println("-------------------------");

    }
}
