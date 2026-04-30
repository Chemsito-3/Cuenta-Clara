package com.cuentaclara;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        ClienteDAO clienteDAO = new ClienteDAO();
        DeudaDAO deudaDAO = new DeudaDAO();

        // ============================
        // CRUD de CLIENTES
        // ============================
        System.out.println("=== CRUD CLIENTES ===");

        // Insertar cliente
        Cliente c1 = new Cliente(0, "Carlos Pérez", "3001234567");
        clienteDAO.insertar(c1);

        // Consultar clientes
        System.out.println("Lista de clientes:");
        List<Cliente> clientes = clienteDAO.consultar();
        for (Cliente c : clientes) {
            System.out.println(c.getId() + " - " + c.getNombre() + " - " + c.getContacto());
        }

        // Actualizar cliente con id=1
        clienteDAO.actualizar(1, "Carlos Actualizado", "3109876543");

        // Eliminar cliente con id=1
        clienteDAO.eliminar(1);

        // Consultar nuevamente
        System.out.println("Lista de clientes después de actualizar/eliminar:");
        clientes = clienteDAO.consultar();
        for (Cliente c : clientes) {
            System.out.println(c.getId() + " - " + c.getNombre() + " - " + c.getContacto());
        }

        // ============================
        // CRUD de DEUDAS
        // ============================
        System.out.println("\n=== CRUD DEUDAS ===");

        // Insertar deuda (ejemplo: asociada al cliente con id=2)
        Deuda d1 = new Deuda(0, 2, 50000.0, "2026-04-30");
        deudaDAO.insertar(d1);

        // Consultar deudas
        System.out.println("Lista de deudas:");
        List<Deuda> deudas = deudaDAO.consultar();
        for (Deuda d : deudas) {
            System.out.println(d.getId() + " - Cliente: " + d.getIdCliente() + " - Monto: " + d.getMonto() + " - Fecha: " + d.getFecha());
        }

        // Actualizar deuda con id=1
        deudaDAO.actualizar(1, 75000.0, "2026-05-01");

        // Eliminar deuda con id=1
        deudaDAO.eliminar(1);

        // Consultar nuevamente
        System.out.println("Lista de deudas después de actualizar/eliminar:");
        deudas = deudaDAO.consultar();
        for (Deuda d : deudas) {
            System.out.println(d.getId() + " - Cliente: " + d.getIdCliente() + " - Monto: " + d.getMonto() + " - Fecha: " + d.getFecha());
        }
    }
}