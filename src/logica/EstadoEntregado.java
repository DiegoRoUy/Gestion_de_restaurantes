package logica;

public class EstadoEntregado extends EstadoPedido {

    public EstadoEntregado(Pedido p) {
        super(p, Pedido.estados.Entregado, "Entregado");
    }

    @Override
    public void confirmarPedido() throws RestaurantException {
        throw new RestaurantException("Ya esta confirmado!");
    }

    @Override
    public void enProceso() throws RestaurantException {
        throw new RestaurantException("Ya fue procesado por un gestor!");
    }

    @Override
    public void finalizarPedido() throws RestaurantException {
        throw new RestaurantException("Ya se finalizó");
    }

    @Override
    public void entregarPedido() throws RestaurantException {
        throw new RestaurantException("El pedido ya esta entregado!");
    }

}
