package ar.com.unpaz.Model;

public class CuentaSueldo extends Cuenta {
    private String empresa;

    public CuentaSueldo(String numeroCuenta, double saldo, String empresa) {
        super(numeroCuenta, saldo);
        this.empresa = empresa;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }
    
    
}
