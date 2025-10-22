package logica;

public abstract class EstadoPedido {

    private Pedido pedido;
    private Pedido.estados estado;
    private String nombre;

    public EstadoPedido(Pedido p, Pedido.estados e, String nombre) {
        this.pedido = p;
        this.estado = e;
        this.nombre = nombre;

    }

    public Pedido.estados getEstado() {
        return estado;
    }

    public String getNombre() {
        return nombre;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public abstract void confirmarPedido() throws RestaurantException;

    public abstract void enProceso() throws RestaurantException;

    public abstract void finalizarPedido() throws RestaurantException;

    public abstract void entregarPedido() throws RestaurantException;

}
