package Inicio;

import IuEscritorio.LoginGestor;
import IuEscritorio.RealizarPedidos;

public class SistemaAtencionRestaurante {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        DatosPrueba.cargar();

        new RealizarPedidos(1).setVisible(true);
        new RealizarPedidos(2).setVisible(true);
        new LoginGestor().setVisible(true);
        new LoginGestor().setVisible(true);

    }

}
