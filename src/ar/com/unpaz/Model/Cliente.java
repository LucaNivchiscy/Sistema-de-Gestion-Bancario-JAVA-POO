package ar.com.unpaz.Model;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String nroCliente;
    private String nombre;
    private String apellido;
    private String dni;
    private Contacto contacto;
    private List<Cuenta> cuentas;

    // Constructor
    public Cliente(String nroCliente, String nombre, String apellido, String dni, Contacto contacto) {
        this.nroCliente = nroCliente;
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.contacto = contacto;
        this.cuentas = new ArrayList<>();
    }
    // add cuenta
    public void addCuenta(Cuenta cuenta) {
        cuentas.add(cuenta);
    }

    // Getters
    public String getNroCliente() {
        return nroCliente;
    }
    public String getNombre() {
        return nombre;
    }
    public String getApellido() {
        return apellido;
    }
    public String getDni() {
        return dni;
    }
    public Contacto getContacto() {
        return contacto;
    }
    public List<Cuenta> getCuentas() {
        return cuentas;
    }

    // Setters
    public void setNroCliente(String nroCliente) {
        this.nroCliente = nroCliente;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public void setDni(String dni) {
        this.dni = dni;
    }
    public void setContacto(Contacto contacto) {
        this.contacto = contacto;
    }
    public void setCuentas(List<Cuenta> cuentas) {
        this.cuentas = cuentas;
    }


}