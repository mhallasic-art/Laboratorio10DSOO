package dao;

import conexion.ConexionBD;
import modelo.Empleado;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDAO {

    public boolean registrar(Empleado e) {
        String sql = "INSERT INTO empleado(dni, nombre) VALUES (?, ?)";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getDni());
            ps.setString(2, e.getNombre());
            ps.executeUpdate();
            return true;

        } catch (SQLException er) {
            System.out.println("Error al registrar empleado: " + er.getMessage());
            return false;
        }
    }

    public List<Empleado> listar() {
        List<Empleado> lista = new ArrayList<>();
        String sql = "SELECT * FROM cliente";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Empleado(
                        rs.getInt("id"),
                        rs.getString("dni"),
                        rs.getString("nombre")
                ));
            }

        } catch (SQLException er) {
            System.out.println("Error al listar empleados: " + er.getMessage());
        }

        return lista;
    }
}