package logica;

import java.util.ArrayList;

public class SistemaServicio {

    ArrayList<Servicio> listaServicios;

    public SistemaServicio() {
        this.listaServicios = new ArrayList();
    }

    public void AgregarServicio(Servicio servicio) {
        if (servicio.getCliente() != null) {
            this.listaServicios.add(servicio);
        }
    }   

    public ArrayList<Servicio> getListaServicios() {
        return listaServicios;
    }

    public ArrayList<Pedido> pedidosPorUP(UnidadProcesadora up) {
        ArrayList<Pedido> listaPedidos = new ArrayList();
        for (Servicio s : this.listaServicios) {
            for (Pedido p : s.getListaPedidos()) {
                if (p.getUp() == up && p.getEstado() == Pedido.estados.Confirmado) {
                    listaPedidos.add(p);
                }
            }
        }
        return listaPedidos;
    }

    public ArrayList<Pedido> pedidosPorUPTomados(UnidadProcesadora up, Gestor gestor) {
        ArrayList<Pedido> listaPedidosTomados = new ArrayList();
        for (Servicio s : this.listaServicios) {
            for (Pedido p : s.getListaPedidos()) {
                if (p.getUp() == up && p.getEstado() != Pedido.estados.Confirmado && p.getEstado() != Pedido.estados.NoConfirmado && p.getGestor() == gestor) {
                    listaPedidosTomados.add(p);
                }
            }
        }
        return listaPedidosTomados;
    }
}
