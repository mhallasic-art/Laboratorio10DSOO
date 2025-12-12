package vista;

import dao.EmpleadoDAO;
import modelo.Empleado;
import javax.swing.*;

public class FrmEmpleado extends JFrame {

    private JTextField txtDni, txtNombre;

    public FrmEmpleado() {
        setTitle("Registrar Empleado");
        setSize(350, 250);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblDni = new JLabel("DNI:");
        JLabel lblNombre = new JLabel("Nombre:");

        txtDni = new JTextField();
        txtNombre = new JTextField();

        JButton btnRegistrar = new JButton("Registrar");

        lblDni.setBounds(20, 20, 80, 25);
        lblNombre.setBounds(20, 60, 80, 25);

        txtDni.setBounds(100, 20, 200, 25);
        txtNombre.setBounds(100, 60, 200, 25);

        btnRegistrar.setBounds(100, 110, 120, 30);

        add(lblDni);
        add(lblNombre);
        add(txtDni);
        add(txtNombre);
        add(btnRegistrar);

        btnRegistrar.addActionListener(e -> registrarEmpleado());
    }

    private void registrarEmpleado() {
        EmpleadoDAO dao = new EmpleadoDAO();
        Empleado emp = new Empleado(0, txtDni.getText(), txtNombre.getText());
        dao.registrar(emp);

        JOptionPane.showMessageDialog(this, "Empleado registrado");
        txtDni.setText("");
        txtNombre.setText("");
    }
}