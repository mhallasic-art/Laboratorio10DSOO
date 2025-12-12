package vista;

import dao.TransaccionDAO;
import modelo.Transaccion;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class FrmMovimientos extends JFrame {

    private JTable tabla;
    private JComboBox<String> cbCuenta;

    public FrmMovimientos() {
        setTitle("Historial de Movimientos");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(null);

        cbCuenta = new JComboBox<>();
        JButton btnBuscar = new JButton("Buscar");
        tabla = new JTable();

        JScrollPane scroll = new JScrollPane(tabla);

        cbCuenta.setBounds(20, 20, 200, 25);
        btnBuscar.setBounds(240, 20, 100, 25);
        scroll.setBounds(20, 70, 550, 260);

        add(cbCuenta);
        add(btnBuscar);
        add(scroll);

        cargarCuentas();
        btnBuscar.addActionListener(e -> buscar());
    }

    private void cargarCuentas() {
        dao.CuentaDAO cdao = new dao.CuentaDAO();
        for (modelo.Cuenta c : cdao.listar()) {
            cbCuenta.addItem(c.getNumero() + "");
        }
    }

    private void buscar() {
        int numeroCuenta = Integer.parseInt(cbCuenta.getSelectedItem().toString());

        TransaccionDAO dao = new TransaccionDAO();
        List<Transaccion> lista = dao.listar(numeroCuenta);

        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Tipo");
        modelo.addColumn("Monto");
        modelo.addColumn("Fecha");

        for (Transaccion t : lista) {
            modelo.addRow(new Object[]{
                t.getId(),
                t.getTipo(),
                t.getMonto(),
                t.getFecha()
            });
        }

        tabla.setModel(modelo);
    }
}