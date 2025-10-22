package logica;

public class Ingrediente {

    private Insumo insumo;
    private int cantidad;

    public Ingrediente(Insumo insumo, int cantidad) {
        this.insumo = insumo;
        this.cantidad = cantidad;
    }

    public boolean validarStockDeInsumo() {
        return insumo.validarStock(cantidad);
    }

    public boolean consumirInsumo() {
        if (validarStockDeInsumo()) {
            insumo.bajarStock(this.cantidad);
            return true;
        }
        return false;
    }

    public void devolverInsumo() {
        insumo.subirStock(this.cantidad);
    }

    public int getCantidad() {
        return cantidad;
    }

    @Override
    public String toString() {
        return "Ingrediente{" + "insumo=" + insumo + ", cantidad=" + cantidad + '}';
    }

}
