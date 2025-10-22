package logica;

import java.util.ArrayList;

public class ClientePreferencial extends ClienteTipo {

    public ClientePreferencial(String tipo) {
        super(tipo);
    }

    @Override
    public String descuentos(Servicio servicio) {
        ArrayList<Pedido> pedidos = servicio.getListaPedidos();
        int costo = 0;
        int costoAgua = 0;
        String pedidosNoConfirmados = "";
        for (Pedido p : pedidos) {
            if (p.getEstado() != Pedido.estados.NoConfirmado) {
                if (p.getItem().getNombre() != "Agua mineral") {
                    costo += p.getItem().getPrecio();
                } else {
                    costoAgua += p.getItem().getPrecio();
                }
            } else {
                pedidosNoConfirmados = "Tienes pedidos sin confirmar! ";
            }
        }
        if (costo > 2000) {
            costo = (int) Math.round(costo * 0.95);
            costoAgua += (costo * 0.05);
        }
        if (costoAgua == 0) {
            return pedidosNoConfirmados + " El costo a pagar es: $" + costo;
        }
        return pedidosNoConfirmados + "Agua mineral invitacion, beneficio aplicado : $ " + costoAgua + " El costo a pagar es: $" + costo;
    }

}
 
