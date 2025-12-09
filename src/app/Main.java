// Archivo: src/app/Main.java
package app;

import model.Reserva;
import service.SistemaReservas;

public class Main {
    public static void main(String[] args) {
        System.out.println("<<< Sistema Básico de Reservas de Salas >>>\n");

        // Inicializar el sistema de reservas
        SistemaReservas sistema = new SistemaReservas();

        // 1. Crear al menos dos reservas y agregarlas al sistema
        Reserva res1 = new Reserva(101, "Acme Corp", "2025-12-15", 3);
        Reserva res2 = new Reserva(102, "Beta Solutions", "2025-12-16", 2);
        Reserva res3 = new Reserva(103, "Gamma Ltd", "2025-12-17", 4);

        sistema.agregarReserva(res1); // Agregada: ID 101
        sistema.agregarReserva(res2); // Agregada: ID 102
        sistema.agregarReserva(res3); // Agregada: ID 103

        // 2. Uso de al menos un setter para modificar datos
        System.out.println("\n--- Usando Setter para Modificar Reserva 101 ---");
        System.out.println("Fecha original de Reserva 101: " + res1.getFecha());
        res1.setFecha("2025-12-18"); // Modificación
        System.out.println("Fecha modificada de Reserva 101: " + res1.getFecha());
        res1.setDuracionHoras(5); // Otra modificación
        System.out.println("Nueva duración de Reserva 101: " + res1.getDuracionHoras() + " hrs");

        // 3. Listar las reservas
        sistema.listarReservas();

        // 4. Mostrar el total de reservas
        System.out.println("\n--- Conteo de Reservas ---");
        System.out.println("Total de reservas activas: " + sistema.contarReservas());

        // 5. Eliminar una reserva por ID usando try/catch para manejo de errores
        System.out.println("\n--- Intentando Eliminar Reserva 102 ---");
        int idAEliminarExitoso = 102;
        try {
            boolean exito = sistema.eliminarReserva(idAEliminarExitoso);
            if (exito) {
                System.out.println("Reserva con ID " + idAEliminarExitoso + " eliminada con éxito.");
            } else {
                throw new Exception("El ID " + idAEliminarExitoso + " no fue encontrado en el sistema.");
            }
        } catch (Exception e) {
            System.err.println("ERROR al eliminar reserva: " + e.getMessage());
        }

        System.out.println("\n--- Intentando Eliminar ID inexistente (999) ---");
        int idAEliminarFallido = 999;
        try {
            boolean exito = sistema.eliminarReserva(idAEliminarFallido);
            if (exito) {
                System.out.println("Reserva con ID " + idAEliminarFallido + " eliminada con éxito.");
            } else {
                throw new Exception("El ID " + idAEliminarFallido + " no fue encontrado en el sistema.");
            }
        } catch (Exception e) {
            System.err.println("ERROR al eliminar reserva: " + e.getMessage());
        }

        sistema.listarReservas();
        System.out.println("\n--- Conteo Final de Reservas ---");
        System.out.println("Total final de reservas activas: " + sistema.contarReservas());
    }
}