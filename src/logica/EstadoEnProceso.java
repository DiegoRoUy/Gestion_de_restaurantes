package logica;

public class EstadoEnProceso extends EstadoPedido {

    public EstadoEnProceso(Pedido p) {
        super(p, Pedido.estados.EnProceso, "En Proceso");
    }

    @Override
    public void confirmarPedido() throws RestaurantException {
        throw new RestaurantException("Ya fue confirmado!");
    }

    @Override
    public void enProceso() throws RestaurantException {
        throw new RestaurantException("Ya esta en proceso!");
    }

    @Override
    public void finalizarPedido() throws RestaurantException {
        getPedido().cambiarEstado(new EstadoFinalizado(getPedido()));
    }

    @Override
    public void entregarPedido() throws RestaurantException {
        throw new RestaurantException("Para entregar el pedido primero hay que finalizarlo!");
    }

}
