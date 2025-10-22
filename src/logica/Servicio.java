package logica;

import java.util.ArrayList;

import observador.Observable;

public class Servicio extends Observable {

    public enum eventos {
        nuevoPedido,
        eliminarPedido,
        actualizarEstado
    }
    private ArrayList<Pedido> listaPedidos;
    private ArrayList<Item> itemsSinStock;
    private int costoTotal;
    private Cliente cliente;
    private Dispositivo dispositivo;

    public Servicio(Cliente cliente, Dispositivo dispo) {

        this.listaPedidos = new ArrayList();
        this.cliente = cliente;
        this.dispositivo = dispo;
    }

    public ArrayList<Pedido> getListaPedidos() {
        return listaPedidos;
    }

    public void setDispositivo(Dispositivo dispositivo) {
        this.dispositivo = dispositivo;
    }

    public int getCostoTotal() {
        return costoTotal;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void AgregarPedido(Item i, String comentario) throws RestaurantException {
        if (i == null) {
            throw new RestaurantException("Debe seleccionar un item");
        }
        if (this == null) {
            throw new RestaurantException("Debe identificarse antes de realizar pedidos");
        }
        Pedido nuevoPedido = new Pedido(i, comentario);
        if (i.itemValido()) {
            nuevoPedido.setServicio(this);
            nuevoPedido.setNombreCliente(cliente.getNombreCompleto());
            this.listaPedidos.add(nuevoPedido);
            costoTotal += nuevoPedido.precioPedido();
            nuevoPedido.setServicio(this);
            this.avisar(Servicio.eventos.nuevoPedido);
            Fachada.getInstancia().avisar(Fachada.eventos.actulizarPedidos);//Para actualizar la lista de pedidos del gestor          
        }
    }

    public void EliminarPedido(Pedido pedido) throws RestaurantException {
        if (pedido.getEstado() == Pedido.estados.Confirmado || pedido.getEstado() == Pedido.estados.NoConfirmado) {
            this.listaPedidos.remove(pedido);
            costoTotal -= pedido.precioPedido();
            if (pedido.getEstado() == Pedido.estados.Confirmado) {
                pedido.getItem().aumentarIngredientesItem();
            }
            this.avisar(Servicio.eventos.eliminarPedido);
            Fachada.getInstancia().avisar(Fachada.eventos.actulizarPedidos);
        } else {
            throw new RestaurantException("Un poco tarde... Ya estamos elaborando este pedido");
        }
    }

    private String mensajeStringItemNoDisponibles(ArrayList<Pedido> listaP) {
        String mensajeSinStock = "";
        for (Pedido p : listaP) {
            mensajeSinStock += "Nos hemos quedado sin stock de: " + p.getItem().getNombre() + " no pudimos avisarte antes\n";

        }
        return mensajeSinStock;
    }

    public void confirmarPedido() throws RestaurantException {
        boolean algunPedidoConfirmado = false;
        ArrayList<Pedido> pedidosSinStock = new ArrayList();
        mensajeStringItemNoDisponibles(pedidosSinStock);
        for (Pedido p : this.listaPedidos) {
            if (p.validar() && p.getEstado() == Pedido.estados.NoConfirmado) {
                p.getItem().bajarIngredientesItem();
                p.estadoConfirmado();
                algunPedidoConfirmado = true;
            }
        }
        for (Pedido p : this.listaPedidos) {
            if (!p.validar() && p.getEstado() == Pedido.estados.NoConfirmado) {
                pedidosSinStock.add(p);
            }
        }
        for (Pedido p : pedidosSinStock) {
            this.listaPedidos.remove(p);
            costoTotal -= p.precioPedido();
        }
        this.avisar(Servicio.eventos.actualizarEstado);
        Fachada.getInstancia().avisar(Fachada.eventos.actulizarPedidos);
        if (mensajeStringItemNoDisponibles(pedidosSinStock) != "") {
            Fachada.getInstancia().avisar(Fachada.eventos.actulizarPedidos);
            throw new RestaurantException(mensajeStringItemNoDisponibles(pedidosSinStock).toString());
        }

        // Fachada.getInstancia().avisar(Fachada.eventos.actulizarPedidos);
        if (!algunPedidoConfirmado) {
            throw new RestaurantException("No hay pedidos nuevos");
        }
    }

    public void finalizarServicio() throws RestaurantException {
        cuentaTotal();//chequear        
        int cantidad = 0;
        for (Pedido p : this.listaPedidos) {
            if (p.getEstado() != Pedido.estados.Entregado && p.getEstado() != Pedido.estados.NoConfirmado) {
                cantidad++;
            }
        }
        if (cantidad != 0) {
            throw new RestaurantException("¡Tienes " + cantidad + " pedidos en proceso, recuerda ir a retirarlos!\n "
                    + cuentaTotal());
        }
    }

    public void finCasoDeUso() {
        this.cliente = null;
        this.dispositivo = null;
    }

    public String cuentaTotal() {
        return this.cliente.calcularDescuento(this);
    }

}
