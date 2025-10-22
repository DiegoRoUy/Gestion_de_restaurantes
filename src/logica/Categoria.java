package logica;

import java.util.ArrayList;

public class Categoria {

    private String nombre;
    private ArrayList<Item> items = new ArrayList();

    public Categoria(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Item> getItems() {
        return items;
    }

    public void agregarItem(Item i) {
        items.add(i);
    }

    public ArrayList<Item> itemDisponibles() {
        ArrayList<Item> itemsDisponibles = new ArrayList();
        for (Item i : this.items) {
            if (i.itemValido()) {
                itemsDisponibles.add(i);
            }
        }
        return itemsDisponibles;
    }

    public String getNombre() {
        return nombre;
    }

}
