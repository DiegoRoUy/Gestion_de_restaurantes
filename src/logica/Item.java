package logica;

import java.util.ArrayList;

public class Item {

    private String nombre;
    private int precio;
    private ArrayList<Ingrediente> ingredientes = new ArrayList();
    private UnidadProcesadora unidadProcesadora;
    private Categoria categoria;

    public Item(String nombre, int precio, UnidadProcesadora unidadProcesadora, Categoria categoria) {
        this.nombre = nombre;
        this.precio = precio;
        this.unidadProcesadora = unidadProcesadora;
        this.categoria = categoria;
        categoria.agregarItem(this);
    }

    public void agregarIngredientes(Ingrediente ingrediente) {
        ingredientes.add(ingrediente);
    }

    public void bajarIngredientesItem() {
        for (Ingrediente i : this.ingredientes) {
            if (i.validarStockDeInsumo()) {
                i.consumirInsumo();
            }
        }
    }

    public void aumentarIngredientesItem() {
        for (Ingrediente i : this.ingredientes) {
            i.devolverInsumo();
        }
    }

    public boolean itemValido() {
        for (Ingrediente i : ingredientes) {
            if (!i.validarStockDeInsumo()) {
                return false;
            }
        }
        return true;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrecio() {
        return precio;
    }

    public UnidadProcesadora getUnidadProcesadora() {
        return unidadProcesadora;
    }

    public Categoria getCategoria() {
        return categoria;
    }

}
