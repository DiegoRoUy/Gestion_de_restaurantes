package controlador;

import java.util.ArrayList;
import logica.Pedido;

public interface VistaGestor {

    public void cargarPedidos(ArrayList<Pedido> pedidos);

    public void mostrarError(String message);

    public void completarTabla(ArrayList<Pedido> pedidos);

    public void limpiarMensaje();

}
