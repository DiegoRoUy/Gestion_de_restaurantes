package logica;

public abstract class ClienteTipo {

    private String tipo;

    public ClienteTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    public abstract String descuentos(Servicio servicio);

}
