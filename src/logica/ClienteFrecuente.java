package logica;

import java.util.ArrayList;

public class ClienteFrecuente extends ClienteTipo {

    public ClienteFrecuente(String tipo) {
        super(tipo);
    }

    @Override
    public String descuentos(Servicio servicio) {
        ArrayList<Pedido> pedidos = servicio.getListaPedidos();
        int costo = 0;
        int valorCafe = 0;
        String pedidosNoConfirmados = "";
        for (Pedido p : pedidos) {
            if (p.getEstado() != Pedido.estados.NoConfirmado) {
                if (p.getItem().getNombre() != "Cafe") {
                    costo += p.getItem().getPrecio();
                } else {
                    valorCafe += p.getItem().getPrecio();
                }
            } else {
                pedidosNoConfirmados = "Tienes pedidos sin confirmar! ";
            }
        }
        if (valorCafe == 0) {
            return pedidosNoConfirmados + "El costo a pagar es: $" + costo;
        }
        return pedidosNoConfirmados + "Cafe invitación, beneficio aplicado: $" + valorCafe + " el costo a pagar es: $" + costo;
    }

}
