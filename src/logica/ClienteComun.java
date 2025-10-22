package logica;

import java.util.ArrayList;

public class ClienteComun extends ClienteTipo {

    public ClienteComun(String tipo) {
        super(tipo);
    }

    @Override
    public String descuentos(Servicio servicio) {
        ArrayList<Pedido> pedidos = servicio.getListaPedidos();
        int costo = 0;
        String pedidosNoConfirmados = "";
        for (Pedido p : pedidos) {
            if (p.getEstado() == Pedido.estados.NoConfirmado) {
                pedidosNoConfirmados = "Tienes pedidos sin confirmar! ";
            } else {
                costo += p.getItem().getPrecio();
            }
        }
        return pedidosNoConfirmados + "El monto a pagar es: $" + costo + ", Pago realizado";
    }
}
