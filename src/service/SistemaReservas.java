package service;

import model.Reserva;
import java.util.ArrayList;
import java.util.List;

public class SistemaReservas {

    private List<Reserva> reservas;

    public SistemaReservas() {
        this.reservas = new ArrayList<>();
    }

    public void agregarReserva(Reserva r) {
        this.reservas.add(r);
        System.out.println("Reserva con ID " + r.getId() + " agregada.");
    }

    public boolean eliminarReserva(int id) {

        for (int i = 0; i < reservas.size(); i++) {

            if (reservas.get(i).getId() == id) {
                reservas.remove(i);
                return true;
            }
        }
        return false;
    }

    public void listarReservas() {
        if (reservas.isEmpty()) {
            System.out.println("\n--- No hay reservas activas ---");
            return;
        }

        System.out.println("\n--- Listado de Reservas Activas (" + contarReservas() + ") ---");
        for (Reserva r : reservas) {

            r.mostrarInfo();
        }
        System.out.println("-------------------------------------------------");
    }

    public int contarReservas() {
        return reservas.size();
    }
}