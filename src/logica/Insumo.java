package logica;

public class Insumo {

    private String nombre;
    private int stockMinimo;
    private int stockActual;

    public Insumo(String nombre, int stockMinimo, int stockActual) {
        this.nombre = nombre;
        this.stockMinimo = stockMinimo;
        this.stockActual = stockActual;
    }

    public int getStockActual() {
        return stockActual;
    }

    public void setStockActual(int stockActual) {
        this.stockActual = stockActual;
    }

    public boolean validarStock(int cantidad) {
        return (stockActual > stockMinimo && stockActual >= cantidad);
    }

    public void subirStock(int cantidad) {
        stockActual += cantidad;
    }

    public void bajarStock(int cantidad) {
        if (stockActual > cantidad) {
            stockActual -= cantidad;
        }
    }
}
