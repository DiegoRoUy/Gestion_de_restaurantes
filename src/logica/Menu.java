package logica;

import java.util.ArrayList;

public class Menu {

    private ArrayList<Categoria> listaCategorias;
    private ArrayList<Item> listaItems;

    private static Menu instancia = new Menu();

    public static Menu getInstancia() {
        return instancia;
    }

    private Menu() {
        this.listaCategorias = new ArrayList();
        this.listaItems = new ArrayList();
    }

    public void agregarCategorias(Categoria categoria) {
        this.listaCategorias.add(categoria);
    }

    public void agregarItems(Item item) {
        this.listaItems.add(item);
    }

    public ArrayList<Item> listaDeIntemsDisponiblesPorCategoria(Categoria cat) {
        ArrayList<Item> listaItemsDisponibles = new ArrayList();
        for (Item i : listaItems) {
            if (i.getCategoria() == cat) {
                if (i.itemValido()) {
                    listaItemsDisponibles.add(i);
                }
            }
        }
        return listaItemsDisponibles;
    }

    public ArrayList<Item> getListaItems() {
        return listaItems;
    }

    public ArrayList<Categoria> getListaCategorias() {
        return listaCategorias;
    }

    public Categoria buscarCategoria(String categoria) {
        for (Categoria c : listaCategorias) {
            if (c.getNombre().equalsIgnoreCase(categoria)) {
                return c;
            }
        }
        return null;
    }

}
