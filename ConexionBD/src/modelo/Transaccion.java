package modelo;

import java.sql.Timestamp;

public class Transaccion {
    private int id;
    private int numeroCuenta;
    private String tipo;
    private double monto;
    private Timestamp fecha;

    public Transaccion() {}

    public Transaccion(int id, int numeroCuenta, String tipo, double monto, Timestamp fecha) {
        this.id = id;
        this.numeroCuenta = numeroCuenta;
        this.tipo = tipo;
        this.monto = monto;
        this.fecha = fecha;
    }

    // Getters y setters
    public int getId() {
        return id;
    }
    public void setId(int id) { 
        this.id = id;
    }
    public int getNumeroCuenta() {
        return numeroCuenta;
    }
    public void setNumeroCuenta(int numeroCuenta) { 
        this.numeroCuenta = numeroCuenta;
    }
    public String getTipo() {
        return tipo;
    }
    public double getMonto() {
        return monto;
    }
    public void setMonto(double monto) { 
        this.monto = monto;
    }
    public Timestamp getFecha() {
        return fecha;
    }
    public void setFecha(Timestamp fecha) { 
        this.fecha = fecha;
    }
}