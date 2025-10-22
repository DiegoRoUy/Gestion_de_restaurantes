package logica;

import java.util.ArrayList;
import observador.Observable;

public class Fachada extends Observable {

    public enum eventos {
        actulizarPedidos,
        cambioEstado,
        // actualizarItemsDisponibles
    }

    private SistemaServicio sistServicio = new SistemaServicio();
    private SistemaAcceso sistAcceso = new SistemaAcceso();

    private static Fachada instancia = new Fachada();

    public static Fachada getInstancia() {
        return instancia;
    }

    private Fachada() {

    }

    public Cliente LoginCliente(String usuario, String password) throws RestaurantException {
        return sistAcceso.loginCliente(usuario, password);
    }

    public Gestor LoginGestor(String usuario, String password) throws RestaurantException {
        return sistAcceso.loginGestor(usuario, password);
    }

    public void LogOutCliente(Cliente cliente) {
        sistAcceso.logOutCliente(cliente);
    }

    public void logOutGestor(Gestor gestor) {
        sistAcceso.logOutGestor(gestor);
    }

    public void AgregarClitenteTipo(ClienteTipo ct) {
        sistAcceso.AgregarClitenteTipo(ct);
    }

    public void AgregarCliente(String usuario, String nombreCompleto, String password, ClienteTipo clienteTipo) {
        sistAcceso.AgregarCliente(usuario, nombreCompleto, password, clienteTipo);
    }

    public void AgregarGestor(String usuario, String nombreCompleto, String password, UnidadProcesadora up) {
        sistAcceso.AgregarGestor(usuario, nombreCompleto, password, up);
    }

    public void AgregarServicio(Servicio servicio) {
        sistServicio.AgregarServicio(servicio);
    }

    public void AgregarDispositivo(int numero) {
        sistAcceso.AgregarDispositivo(numero);
    }

    public ArrayList<ClienteTipo> getListaclientetipos() {
        return sistAcceso.getListaclientetipos();
    }

    public ArrayList<Gestor> getListaGestor() {
        return sistAcceso.getListaGestor();
    }

    public ArrayList<Cliente> getListaCliente() {
        return sistAcceso.getListaCliente();
    }

    public ArrayList<Pedido> pedidosPorUP(UnidadProcesadora up) {
        return sistServicio.pedidosPorUP(up);

    }

    public ArrayList<Pedido> pedidosPorUPTomados(UnidadProcesadora up, Gestor gestor) {
        return sistServicio.pedidosPorUPTomados(up, gestor);
    }

    public ArrayList<Servicio> getListaServicios() {
        return sistServicio.getListaServicios();
    }
}
