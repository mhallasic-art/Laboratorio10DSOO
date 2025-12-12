package modelo;

public class Cuenta {
    private int numero;
    private int idCliente;
    private double saldo;

    public Cuenta() {}

    public Cuenta(int numero, int idCliente, double saldo) {
        this.numero = numero;
        this.idCliente = idCliente;
        this.saldo = saldo;
    }

    // Getters y setters
     public int getNumero() {
        return numero;
    }
    public void setNumero(int numero) { 
        this.numero = numero;
    }
    public int idCliente() {
        return idCliente;
    }
    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }
    public double getSaldo() {
        return saldo;
    }
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getIdCliente() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}