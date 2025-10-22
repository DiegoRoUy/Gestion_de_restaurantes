package logica;

import java.util.Objects;

public class Cliente extends Usuario {

    private ClienteTipo tipoCliente;
    private String numeroCliente;
    private Servicio servicio;

    public Cliente(String usuario, String nombreCompleto, String password, ClienteTipo cliente) {
        super(usuario, nombreCompleto, password);
        this.tipoCliente = cliente;
        this.numeroCliente = usuario;
        this.servicio = null;
    }

    public void setNumeroCliente(String numeroCliente) {
        this.numeroCliente = numeroCliente;
    }

    public String getNumeroCliente() {
        return numeroCliente;
    }

    public Servicio getServicio() {
        return servicio;
    }

    public void setServicio(Servicio servicio) {
        this.servicio = servicio;
    }

    public ClienteTipo getTipoCliente() {
        return tipoCliente;
    }

    public boolean Validar() {
        if (super.Validar() && tipoCliente != null) {
            return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Cliente other = (Cliente) obj;
        return Objects.equals(super.getUsuario(), other.getUsuario());
    }

    public String calcularDescuento(Servicio aThis) {
        return tipoCliente.descuentos(aThis);
    }

}
