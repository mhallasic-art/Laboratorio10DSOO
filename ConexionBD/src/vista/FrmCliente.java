package vista;

import dao.ClienteDAO;
import modelo.Cliente;
import javax.swing.*;

public class FrmCliente extends JFrame {

    private JTextField txtDni, txtNombre;

    public FrmCliente() {
        setTitle("Registrar Cliente");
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

        btnRegistrar.addActionListener(e -> registrarCliente());
    }

    private void registrarCliente() {
        ClienteDAO dao = new ClienteDAO();
        Cliente c = new Cliente(0, txtDni.getText(), txtNombre.getText());
        dao.registrar(c);

        JOptionPane.showMessageDialog(this, "Cliente registrado");
        txtDni.setText("");
        txtNombre.setText("");
    }
}