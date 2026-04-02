package ar.com.unpaz.Model;

public class Contacto {
    private String provincia;
    private String ciudad;
    private String direccion;
    private String email;
    private String telefono;

    // Constructor
    public Contacto(String provincia, String ciudad, String direccion, String email, String telefono) {
        this.provincia = provincia;
        this.ciudad = ciudad;
        this.direccion = direccion;
        this.email = email;
        this.telefono = telefono;
    }

    // Getters
    public String getProvincia() {
        return provincia;
    }
    public String getCiudad() {
        return ciudad;
    }
    public String getDireccion() {
        return direccion;
    }
    public String getEmail() {
        return email;
    }
    public String getTelefono() {
        return telefono;
    }

    // Setters
    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }
    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
}
