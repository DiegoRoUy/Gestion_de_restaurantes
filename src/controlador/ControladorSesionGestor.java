package controlador;

import logica.Fachada;
import logica.Gestor;
import logica.RestaurantException;

public class ControladorSesionGestor {

    private VistaLoginGestor vista;
    private Gestor gestor;

    public ControladorSesionGestor(VistaLoginGestor vista) {
        this.vista = vista;
        gestor = null;
    }

    public void loginGestor(String usu, String pass) {
        try {
            gestor = Fachada.getInstancia().LoginGestor(usu, pass);
        } catch (RestaurantException e) {
            vista.mostrarError(e.getMessage());
        }
    }

    public void logOutGestor() {
        Fachada.getInstancia().logOutGestor(gestor);
    }

    public Gestor getGestor() {
        return gestor;
    }
}
