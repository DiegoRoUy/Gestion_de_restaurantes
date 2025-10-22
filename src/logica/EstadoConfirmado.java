package logica;

public class EstadoConfirmado extends EstadoPedido {

    public EstadoConfirmado(Pedido p) {
        super(p, Pedido.estados.Confirmado, "Confirmado");
    }

    @Override
    public void confirmarPedido() throws RestaurantException {
        throw new RestaurantException("No hay pedidos nuevos! Prueba");
    }

    @Override
    public void enProceso() {
        getPedido().cambiarEstado(new EstadoEnProceso(getPedido()));
    }

    @Override
    public void finalizarPedido() {
        getPedido().cambiarEstado(new EstadoFinalizado(getPedido()));
    }

    @Override
    public void entregarPedido() throws RestaurantException {
        throw new RestaurantException("Aun no fue tomado por un gestor");
    }

}
