package logica;

public class UnidadProcesadora {

    private String nombre;
    private Pedido pedido;

    public UnidadProcesadora(String nombre) {
        this.nombre = nombre;
        this.pedido = null;
    }

    public String getNombre() {
        return nombre;
    }

    public Pedido getPedido() {
        return pedido;
    }

}
