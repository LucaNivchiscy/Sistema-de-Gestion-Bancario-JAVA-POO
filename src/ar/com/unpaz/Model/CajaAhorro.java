package ar.com.unpaz.Model;

public class CajaAhorro extends Cuenta {
    private double interes;

    public CajaAhorro(String numeroCuenta, double saldo, double interes) {
        super(numeroCuenta, saldo);
        this.interes = interes;
    }

    public double getInteres() {
        return interes;
    }

    public void setInteres(double interes) {
        this.interes = interes;
    }
    
    
}
