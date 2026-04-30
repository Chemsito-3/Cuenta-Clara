package com.cuentaclara;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DeudaDAO {

    // INSERTAR
    public void insertar(Deuda deuda) {
        try (Connection conn = ConexionBD.conectar()) {
            String sql = "INSERT INTO deudas(id_cliente, monto, fecha) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, deuda.getIdCliente());
            ps.setDouble(2, deuda.getMonto());
            ps.setString(3, deuda.getFecha());
            ps.executeUpdate();
            System.out.println("Deuda insertada correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // CONSULTAR
    public List<Deuda> consultar() {
        List<Deuda> lista = new ArrayList<>();
        try (Connection conn = ConexionBD.conectar()) {
            String sql = "SELECT * FROM deudas";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                lista.add(new Deuda(
                    rs.getInt("id"),
                    rs.getInt("id_cliente"),
                    rs.getDouble("monto"),
                    rs.getString("fecha")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // ACTUALIZAR
    public void actualizar(int id, double nuevoMonto, String nuevaFecha) {
        try (Connection conn = ConexionBD.conectar()) {
            String sql = "UPDATE deudas SET monto=?, fecha=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setDouble(1, nuevoMonto);
            ps.setString(2, nuevaFecha);
            ps.setInt(3, id);
            ps.executeUpdate();
            System.out.println("Deuda actualizada correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ELIMINAR
    public void eliminar(int id) {
        try (Connection conn = ConexionBD.conectar()) {
            String sql = "DELETE FROM deudas WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Deuda eliminada correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}