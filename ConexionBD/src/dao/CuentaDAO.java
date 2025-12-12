package dao;

import conexion.ConexionBD;
import modelo.Cuenta;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CuentaDAO {

    public boolean crear(int idCliente) {
        String sql = "INSERT INTO cuenta(idCliente, saldo) VALUES (?, 0)";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idCliente);
            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error al crear cuenta: " + e.getMessage());
            return false;
        }
    }

    public List<Cuenta> listar() {
        List<Cuenta> lista = new ArrayList<>();
        String sql = "SELECT * FROM cuenta";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Cuenta(
                        rs.getInt("numero"),
                        rs.getInt("idCliente"),
                        rs.getDouble("saldo")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
}