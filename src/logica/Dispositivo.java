package logica;

public class Dispositivo {

    private int numero;
    private Cliente cliente;

    public Dispositivo(int numero) {
        this.numero = numero;
        this.cliente = null;
    }

    public int getNumero() {
        return numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
}
