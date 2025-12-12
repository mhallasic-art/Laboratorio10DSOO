package vista;

import dao.CuentaDAO;
import dao.ClienteDAO;
import modelo.Cliente;
import javax.swing.*;
import java.util.List;

public class FrmCuenta extends JFrame {

    private JComboBox<String> cbClientes;

    public FrmCuenta() {
        setTitle("Crear Cuenta");
        setSize(350, 250);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblCliente = new JLabel("Cliente:");
        cbClientes = new JComboBox<>();
        JButton btnCrear = new JButton("Crear Cuenta");

        lblCliente.setBounds(20, 20, 80, 25);
        cbClientes.setBounds(100, 20, 200, 25);
        btnCrear.setBounds(100, 70, 150, 30);

        add(lblCliente);
        add(cbClientes);
        add(btnCrear);

        cargarClientes();

        btnCrear.addActionListener(e -> crearCuenta());
    }

    private void cargarClientes() {
        ClienteDAO dao = new ClienteDAO();
        List<Cliente> lista = dao.listar();
        for (Cliente c : lista) {
            cbClientes.addItem(c.getId() + " - " + c.getNombre());
        }
    }

    private void crearCuenta() {
        String seleccionado = (String) cbClientes.getSelectedItem();
        int idCliente = Integer.parseInt(seleccionado.split(" - ")[0]);

        CuentaDAO dao = new CuentaDAO();
        dao.crear(idCliente);

        JOptionPane.showMessageDialog(this, "Cuenta creada correctamente");
    }
}