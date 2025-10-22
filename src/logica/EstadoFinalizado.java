package logica;

public class EstadoFinalizado extends EstadoPedido {

    public EstadoFinalizado(Pedido p) {
        super(p, Pedido.estados.Finalizado, "Finalizdo");
    }

    @Override
    public void confirmarPedido() throws RestaurantException {
        throw new RestaurantException("Ya fue confirmado!");
    }

    @Override
    public void enProceso() throws RestaurantException {
        throw new RestaurantException("Ya fue tomado por un gestor!");
    }

    @Override
    public void finalizarPedido() throws RestaurantException {
        throw new RestaurantException("El pedido ya está finalizado!");
    }

    @Override
    public void entregarPedido() {
        getPedido().cambiarEstado(new EstadoEntregado(getPedido()));
    }

}
