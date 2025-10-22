package logica;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Pedido {

    private Item item;
    private EstadoPedido estado = new EstadoNoConfirmado(this);
    private UnidadProcesadora up;
    private String comentario;
    private Gestor gestor;
    private int precio;
    private Date fechaPedido = new Date();
    private Servicio servicio;
    private String nombreCliente;

    public enum estados {
        NoConfirmado,
        Confirmado,
        EnProceso,
        Finalizado,
        Entregado
    }

    public Pedido(Item item, String comentario) {
        ///////////////////////////
        this.item = item;
        this.up = item.getUnidadProcesadora();
        this.comentario = comentario;
    }

    public Item getItem() {
        return item;
    }

    public String getNombreEstado() {
        return estado.getNombre();
    }

    public estados getEstado() {
        return estado.getEstado();
    }

    public UnidadProcesadora getUp() {
        return up;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public Gestor getGestor() {
        return gestor;
    }

    public String getFechaPedido() {
        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        return formatter.format(fechaPedido);
    }

    public void setGestor(Gestor gestor) {
        this.gestor = gestor;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente.split(" ")[0];
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public Servicio getServicio() {
        return servicio;
    }

    public void setServicio(Servicio servicio) {
        this.servicio = servicio;
    }

    ////////////Metodos ///////////////////   
    public void cambiarEstado(EstadoPedido ep) {
        this.estado = ep;
        Fachada.getInstancia().avisar(Fachada.eventos.cambioEstado);
    }

    public void estadoConfirmado() throws RestaurantException {
        estado.confirmarPedido();
    }

    public void estadoEnProceso() throws RestaurantException {
        estado.enProceso();
    }

    public void estadoEntregado() throws RestaurantException {
        estado.entregarPedido();
    }

    public void estadoFinalizado() throws RestaurantException {
        estado.finalizarPedido();
    }

    public String mostrarGestor() {
        String g = "";
        if (gestor != null) {
            g = gestor.getNombreCompleto();
        }
        return g;
    }

    public String mostrarUp() {
        String unidad = "";
        if (this.getEstado() != this.getEstado().NoConfirmado) {
            unidad = this.up.getNombre();
        }
        return unidad;
    }

    public void tomarPedido(Gestor gestor) throws RestaurantException {
        if (this != null) {
            this.estado.enProceso();
            this.gestor = gestor;
            Fachada.getInstancia().avisar(Fachada.eventos.actulizarPedidos);
        } else {
            throw new RestaurantException("Debe seleccionar un pedido");
        }
    }

    public void finalizarPedido(Gestor gestor) throws RestaurantException {
        if (this != null) {
            this.estado.finalizarPedido();
            this.gestor = gestor;
            Fachada.getInstancia().avisar(Fachada.eventos.actulizarPedidos);
        } else {
            throw new RestaurantException("Debe seleccionar un pedido");
        }
    }

    public void entregarPedido(Gestor gestor) throws RestaurantException {
        if (this != null) {
            this.estado.entregarPedido();
            this.gestor = gestor;
            Fachada.getInstancia().avisar(Fachada.eventos.actulizarPedidos);//p
        } else {
            throw new RestaurantException("Debe seleccionar un pedido");
        }
    }

    public boolean itemValido(Item i) {
        return i.itemValido();
    }

    public boolean validar() {
        return this.item.itemValido();
    }

    public int precioPedido() {
        return item.getPrecio();
    }

}
