package logica;

import java.util.Objects;

public class Gestor extends Usuario {

    private String usuario;
    private UnidadProcesadora unidad;
    private boolean esaLogueado;

    public Gestor(String usuario, String nombreCompleto, String password, UnidadProcesadora up) {
        super(usuario, nombreCompleto, password);
        this.unidad = up;
        this.usuario = usuario;
        this.esaLogueado = false;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public UnidadProcesadora getUnidad() {
        return unidad;
    }

    public void setUnidad(UnidadProcesadora unidad) {
        this.unidad = unidad;
    }

    public boolean getEsaLogueado() {
        return esaLogueado;
    }

    public void setEsaLogueado(boolean esaLogueado) {
        this.esaLogueado = esaLogueado;
    }
}
