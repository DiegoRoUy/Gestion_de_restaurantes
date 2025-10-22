package logica;

import java.util.ArrayList;

public class ClienteDeLaCasa extends ClienteTipo {

    public ClienteDeLaCasa(String tipo) {
        super(tipo);
    }

    @Override
    public String descuentos(Servicio servicio) {
        ArrayList<Pedido> pedidos = servicio.getListaPedidos();
        String pedidosNoConfirmados = "";
        int costo = 0;
        for (Pedido p : pedidos) {
            if (p.getEstado() != Pedido.estados.NoConfirmado) {
                costo += p.getItem().getPrecio();
            } else {
                pedidosNoConfirmados = "Tienes pedidos sin confirmar! ";
            }
        }
        if (costo < 500) {
            return pedidosNoConfirmados + "El costo a pagar es: $" + "0" + " beneficio del cliente es: $" + costo;
        } else {
            return pedidosNoConfirmados + "El costo a pagar es: $" + (costo - 500) + " beneficio del cliente es: $" + 500;
        }
    }

}
