package servicio;

import conexion.ConexionBD;
import java.sql.*;

public class ServicioTransaccion {

    public boolean depositar(int numeroCuenta, double monto) {
        String insertMov = "INSERT INTO transaccion(numeroCuenta, tipo, monto) VALUES (?, 'DEPOSITO', ?)";
        String updateSaldo = "UPDATE cuenta SET saldo = saldo + ? WHERE numero = ?";

        try (Connection con = ConexionBD.conectar()) {
            con.setAutoCommit(false);

            PreparedStatement ps1 = con.prepareStatement(insertMov);
            ps1.setInt(1, numeroCuenta);
            ps1.setDouble(2, monto);
            ps1.executeUpdate();

            PreparedStatement ps2 = con.prepareStatement(updateSaldo);
            ps2.setDouble(1, monto);
            ps2.setInt(2, numeroCuenta);
            ps2.executeUpdate();

            con.commit();
            return true;

        } catch (Exception e) {
            System.out.println("Error en depósito: " + e);
            return false;
        }
    }

    public boolean retirar(int numeroCuenta, double monto) {
        String validarSaldo = "SELECT saldo FROM cuenta WHERE numero = ?";
        String insertMov = "INSERT INTO transaccion(numeroCuenta, tipo, monto) VALUES (?, 'RETIRO', ?)";
        String updateSaldo = "UPDATE cuenta SET saldo = saldo - ? WHERE numero = ?";

        try (Connection con = ConexionBD.conectar()) {

            con.setAutoCommit(false);

            PreparedStatement pv = con.prepareStatement(validarSaldo);
            pv.setInt(1, numeroCuenta);
            ResultSet rs = pv.executeQuery();
            rs.next();

            double saldo = rs.getDouble("saldo");
            if (monto > saldo)
                return false;

            PreparedStatement ps1 = con.prepareStatement(insertMov);
            ps1.setInt(1, numeroCuenta);
            ps1.setDouble(2, monto);
            ps1.executeUpdate();

            PreparedStatement ps2 = con.prepareStatement(updateSaldo);
            ps2.setDouble(1, monto);
            ps2.setInt(2, numeroCuenta);
            ps2.executeUpdate();

            con.commit();
            return true;

        } catch (Exception e) {
            System.out.println("Error en retiro: " + e);
            return false;
        }
    }
}