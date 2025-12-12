package dao;

import conexion.ConexionBD;
import modelo.Transaccion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransaccionDAO {

    public List<Transaccion> listar(int numeroCuenta) {

        List<Transaccion> lista = new ArrayList<>();
        String sql = "SELECT * FROM transaccion WHERE numeroCuenta = ? ORDER BY fecha DESC";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, numeroCuenta);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                lista.add(new Transaccion(
                        rs.getInt("id"),
                        rs.getInt("numeroCuenta"),
                        rs.getString("tipo"),
                        rs.getDouble("monto"),
                        rs.getTimestamp("fecha")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
}