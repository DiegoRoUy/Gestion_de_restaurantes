
package logica;

public class EstadoNoConfirmado extends EstadoPedido {

    public EstadoNoConfirmado(Pedido p) {
        super(p, Pedido.estados.NoConfirmado, "Sin Confirmar");
    }

    @Override
    public void confirmarPedido() {
        getPedido().cambiarEstado(new EstadoConfirmado(getPedido()));
    }

    @Override
    public void enProceso() throws RestaurantException {
        throw new RestaurantException("Aun no fue tomado por un gestor");
    }

    @Override
    public void finalizarPedido() throws RestaurantException {
        throw new RestaurantException("Tienes pedidos sin confirmar!");
    }

    @Override
    public void entregarPedido() throws RestaurantException {
        throw new RestaurantException("Aun no fue tomado por un gestor");
    }

}
