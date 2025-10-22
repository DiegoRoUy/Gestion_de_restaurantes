package controlador;

import java.util.ArrayList;
import logica.Fachada;
import logica.Gestor;
import logica.Pedido;
import logica.RestaurantException;
import observador.Observable;
import observador.Observador;

public class ControladorGestor implements Observador {

    private Gestor gestor;
    private VistaGestor vista;

    public ControladorGestor(Gestor gestor, VistaGestor vista) {
        this.gestor = gestor;
        this.vista = vista;
        Fachada.getInstancia().agregarObservador(this);
        inicializarVista();
    }

    public ArrayList<Pedido> pedidosPorUp() {
        return Fachada.getInstancia().pedidosPorUP(gestor.getUnidad());
    }

    private void inicializarVista() {
        vista.cargarPedidos(Fachada.getInstancia().pedidosPorUP(gestor.getUnidad()));
        vista.completarTabla(Fachada.getInstancia().pedidosPorUPTomados(gestor.getUnidad(), gestor));
    }

    @Override
    public void actualizar(Object evento, Observable origen) {
        if (evento == Fachada.eventos.actulizarPedidos) {
            vista.cargarPedidos(Fachada.getInstancia().pedidosPorUP(gestor.getUnidad()));
            vista.completarTabla(Fachada.getInstancia().pedidosPorUPTomados(gestor.getUnidad(), gestor));
        }
       
    }

    public ArrayList<Pedido> pedidosTomadosPorUp() {
        return Fachada.getInstancia().pedidosPorUPTomados(gestor.getUnidad(), gestor);
    }

    public void tomarPedido(Pedido pedido) {
        try {
            if (pedido != null) {
                pedido.tomarPedido(gestor);
                vista.limpiarMensaje();
            } else {
                vista.mostrarError("Debe seleccionar un pedido");
            }
        } catch (RestaurantException e) {
            vista.mostrarError(e.getMessage());
        }
    }

    public void finalizarPedido(Pedido pedido) {
        try {
            if (pedido != null) {
                pedido.finalizarPedido(gestor);
                vista.limpiarMensaje();
            } else {
                vista.mostrarError("Debe seleccionar un pedido");
            }
        } catch (RestaurantException e) {
            vista.mostrarError(e.getMessage());
        }
    }

    public void entregarPedido(Pedido pedido) {
        try {
            if (pedido != null) {
                pedido.entregarPedido(gestor);
                vista.limpiarMensaje();
            } else {
                vista.mostrarError("Debe seleccionar un pedido");
            }
        } catch (RestaurantException e) {
            vista.mostrarError(e.getMessage());
        }
    }

    public boolean cerrarSesionGestor() {
        if (!this.hayPedidosPendientes()) {
            gestor.setEsaLogueado(false);
            Fachada.getInstancia().quitarObservador(this);
            return true;
        } else {
            vista.mostrarError("Tiene pedidos pendientes");
            return false;
        }
    }

    private boolean hayPedidosPendientes() {
        ArrayList<Pedido> listaPedidosCerrarSesion = this.pedidosTomadosPorUp();
        for (Pedido p : listaPedidosCerrarSesion) {
            if (p.getEstado() != Pedido.estados.Entregado) {
                return true;
            }
        }
        return false;
    }
}
