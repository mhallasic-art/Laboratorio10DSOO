package vista;

import servicio.ServicioTransaccion;
import dao.CuentaDAO;
import modelo.Cuenta;

import javax.swing.*;
import java.util.List;

public class FrmTransacciones extends JFrame {

    private JComboBox<String> cbCuentas;
    private JTextField txtMonto;

    public FrmTransacciones() {
        setTitle("Depósitos y Retiros");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblCuenta = new JLabel("Cuenta:");
        JLabel lblMonto = new JLabel("Monto:");

        cbCuentas = new JComboBox<>();
        txtMonto = new JTextField();

        JButton btnDeposito = new JButton("Depositar");
        JButton btnRetiro = new JButton("Retirar");

        lblCuenta.setBounds(20, 20, 80, 25);
        cbCuentas.setBounds(110, 20, 200, 25);

        lblMonto.setBounds(20, 60, 80, 25);
        txtMonto.setBounds(110, 60, 200, 25);

        btnDeposito.setBounds(60, 120, 120, 35);
        btnRetiro.setBounds(200, 120, 120, 35);

        add(lblCuenta);
        add(cbCuentas);
        add(lblMonto);
        add(txtMonto);
        add(btnDeposito);
        add(btnRetiro);

        cargarCuentas();

        btnDeposito.addActionListener(e -> depositar());
        btnRetiro.addActionListener(e -> retirar());
    }

    private void cargarCuentas() {
        CuentaDAO dao = new CuentaDAO();
        List<Cuenta> lista = dao.listar();
        for (Cuenta c : lista) {
            cbCuentas.addItem(c.getNumero() + " - Cliente " + c.getIdCliente());
        }
    }

    private void depositar() {
        ServicioTransaccion st = new ServicioTransaccion();
        int numeroCuenta = Integer.parseInt(cbCuentas.getSelectedItem().toString().split(" - ")[0]);
        double monto = Double.parseDouble(txtMonto.getText());

        st.depositar(numeroCuenta, monto);
        JOptionPane.showMessageDialog(this, "Depósito realizado");
    }

    private void retirar() {
        ServicioTransaccion st = new ServicioTransaccion();
        int numeroCuenta = Integer.parseInt(cbCuentas.getSelectedItem().toString().split(" - ")[0]);
        double monto = Double.parseDouble(txtMonto.getText());

        boolean ok = st.retirar(numeroCuenta, monto);

        if (ok) {
            JOptionPane.showMessageDialog(this, "Retiro realizado");
        } else {
            JOptionPane.showMessageDialog(this, "Saldo insuficiente");
        }
    }
}