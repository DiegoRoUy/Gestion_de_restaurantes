package controlador;

import java.util.ArrayList;
import logica.Categoria;
import logica.Cliente;
import logica.EstadoPedido;
import logica.Fachada;
import logica.Item;
import logica.Menu;
import logica.Pedido;
import logica.RestaurantException;
import logica.Servicio;
import observador.Observable;
import observador.Observador;

public class ControladorCliente implements Observador {

    private VistaCliente vista;
    private Cliente cliente;
    private Categoria cat;
    private Servicio servicio;

    Menu menu = Menu.getInstancia();

    public ControladorCliente(VistaCliente vista) {
        this.vista = vista;
        this.cliente = null;
        this.servicio = null;
        inicializarVista();
    }

    public Servicio getServicio() {
        return servicio;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void loginCliente(String numero, String password) {
        try {
            if (servicio == null) {
                cliente = Fachada.getInstancia().LoginCliente(numero, password);
                if (cliente != null) {
                    vista.mostrarError("");
                    servicio = cliente.getServicio();
                    servicio.agregarObservador(this);
                    Fachada.getInstancia().agregarObservador((Observador) this);
                }
            } else {
                vista.mostrarError("Debe primero finalizar el servicio");
            }
        } catch (RestaurantException e) {
            vista.mostrarError(e.getMessage());
        }
    }

    public void logOut() {
        Fachada.getInstancia().LogOutCliente(cliente);
        servicio.quitarObservador(this);
        this.servicio.finCasoDeUso();
        this.servicio = null;
        this.cliente = null;
        Fachada.getInstancia().quitarObservador(this);
    }

    private void inicializarVista() {
        vista.cargarCategorias(menu.getListaCategorias());
        mostrarCostoTotal();
    }

    public Categoria buscsarCategoria(int pos) {
        Categoria seleccionada = menu.getListaCategorias().get(pos);
        return seleccionada;
    }

    public ArrayList<Item> itemsPorCategoria(Categoria cate) {
        this.cat = cate;
        ArrayList<Item> items = cate.itemDisponibles();
        return items;
    }

    public ArrayList<Item> listaAMostrarItems() {
        if (cat == null) {
            return new ArrayList<Item>();
        }
        return itemsPorCategoria(cat);
    }

    public void agregarPedido(Item i, String comentario) {
        try {
            if (servicio == null) {
                vista.mostrarError("Debe identificarse antes de realizar pedidos");
            } else {
                this.servicio.AgregarPedido(i, comentario);
            }
        } catch (RestaurantException e) {
            vista.mensajeDelSistema(e.getMessage());

        }
    }

    public void eliminarPedido(Pedido pedido) {
        try {
            if (servicio == null) {
                vista.mostrarError("Debe identificarse antes de eliminar pedidos");
            } else {
                if (pedido != null) {
                    this.servicio.EliminarPedido(pedido);
                } else {
                    vista.mostrarError("Debe seleccionar un pedido");
                }
            }
        } catch (RestaurantException e) {
            vista.mensajeDelSistema(e.getMessage());
        }
    }

    public void confirmarPedido() {
        try {
            if (servicio != null) {
                servicio.confirmarPedido();
            } else {
                vista.mostrarError("Debe identificarse antes de confirmar el servicio");
            }
        } catch (RestaurantException e) {
            vista.mensajeDelSistema(e.getMessage());
        }
    }

    public void finalizarServicio() {
        try {
            if (cliente == null) {
                vista.mostrarError("Debe identificarse antes de finalizar el servicio");
            } else {
                if (servicio.getListaPedidos().size() == 0) {
                    vista.limpiarCampos();
                    this.logOut();
                } else {
                    vista.mostrarBtnCofirmar();
                    servicio.finalizarServicio();
                }
            }
        } catch (RestaurantException e) {
            vista.mensajeDelSistema(e.getMessage());
        }
    }

    public String mostrarCostoEnPantalla() {
        if (servicio == null) {
            return String.valueOf(0);
        }
        return String.valueOf(this.servicio.getCostoTotal());
    }

    public String mostrarCostoTotal() {
        if (servicio == null) {
            return String.valueOf("Debe identificarse antes de finalizar el servicio");
        }
        return String.valueOf(this.servicio.cuentaTotal());
    }

    public ArrayList<Pedido> listaPedidos(Servicio ser) {
        return ser.getListaPedidos();
    }

    @Override
    public void actualizar(Object evento, Observable origen) {
        if (evento == Fachada.eventos.actulizarPedidos) {
            vista.cargarPedidosDelCliente(servicio.getListaPedidos());
            vista.listaObjetosItem(listaAMostrarItems());
            vista.costoServicio();
        }
        if (evento == Servicio.eventos.nuevoPedido || evento == Servicio.eventos.eliminarPedido) {
            vista.mostrarError("");
            vista.mensajeDelSistema("");
        }
        if (evento == Fachada.eventos.cambioEstado) {
            vista.cargarPedidosDelCliente(servicio.getListaPedidos());
            vista.listaObjetosItem(listaAMostrarItems());
        }
    }

}
