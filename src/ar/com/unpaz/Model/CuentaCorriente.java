package ar.com.unpaz.Model;

public class CuentaCorriente extends Cuenta { 
    private double limiteDescubierto;

    public CuentaCorriente(String numeroCuenta, double saldo, double limiteDescubierto) {
        super(numeroCuenta, saldo);
        this.limiteDescubierto = limiteDescubierto;
    }

    public double getLimiteDescubierto() {
        return limiteDescubierto;
    }

    public void setLimiteDescubierto(double limiteDescubierto) {
        this.limiteDescubierto = limiteDescubierto;
    }
}
