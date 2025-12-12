package vista;

import javax.swing.*;

public class MenuPrincipal extends JFrame {

    public MenuPrincipal() {
        setTitle("Banco Los Andes - Sistema Bancario");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JButton btnClientes = new JButton("Registrar Cliente");
        JButton btnEmpleados = new JButton("Registrar Empleado");
        JButton btnCuenta = new JButton("Crear Cuenta");
        JButton btnTransacciones = new JButton("Depósitos y Retiros");
        JButton btnMovimientos = new JButton("Historial de Movimientos");

        btnClientes.setBounds(100, 40, 200, 40);
        btnEmpleados.setBounds(100, 90, 200, 40);
        btnCuenta.setBounds(100, 140, 200, 40);
        btnTransacciones.setBounds(100, 190, 200, 40);
        btnMovimientos.setBounds(100, 240, 200, 40);

        add(btnClientes);
        add(btnEmpleados);
        add(btnCuenta);
        add(btnTransacciones);
        add(btnMovimientos);

        btnClientes.addActionListener(e -> new FrmCliente().setVisible(true));
        btnEmpleados.addActionListener(e -> new FrmEmpleado().setVisible(true));
        btnCuenta.addActionListener(e -> new FrmCuenta().setVisible(true));
        btnTransacciones.addActionListener(e -> new FrmTransacciones().setVisible(true));
        btnMovimientos.addActionListener(e -> new FrmMovimientos().setVisible(true));
    }

    public static void main(String[] args) {
        new MenuPrincipal().setVisible(true);
    }
}