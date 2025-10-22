package controlador;

import java.util.ArrayList;
import logica.Categoria;
import logica.Item;

import logica.Pedido;

public interface VistaCliente {

    public void mostrarError(String message);

    public void cargarCategorias(ArrayList<Categoria> categorias);

    public void categoriaSeleccionada();

    public void cargarPedidosDelCliente(ArrayList<Pedido> listaPedidos);

    public void costoServicio();

    public void mensajeDelSistema(String message);

    public void listaObjetosItem(ArrayList<Item> listaItems);

    public void limpiarCampos();

    public void mostrarBtnCofirmar();

}
