package logica;

import java.util.ArrayList;

public class SistemaAcceso {
    private ArrayList<Cliente> listaCliente = new ArrayList();
    private ArrayList<Gestor> listaGestor = new ArrayList();
    private ArrayList<ClienteTipo> listaclientetipos = new ArrayList();
    private ArrayList<Dispositivo> listaDispositivos = new ArrayList();

    ///GET
    public ArrayList<ClienteTipo> getListaclientetipos() {
        return listaclientetipos;
    }

    public ArrayList<Cliente> getListaCliente() {
        return listaCliente;
    }

    public ArrayList<Gestor> getListaGestor() {
        return listaGestor;
    }

    ////Metodos
   public Cliente loginCliente(String usuario, String password) throws RestaurantException {
        Cliente cliente = (Cliente) this.buscarUsuario(usuario, password, listaCliente);
        if (cliente == null) {
            throw new RestaurantException("Credenciales incorrectas.");
        }
        if (cliente.getServicio() != null) {
            throw new RestaurantException("Usted ya esta identificado en otro dispositivo");
        }
        Dispositivo d = DispositivoLibre();
        Servicio servicio = new Servicio(cliente, d);
        d.setCliente(cliente);
        cliente.setServicio(servicio);
        Fachada.getInstancia().AgregarServicio(servicio);
        return cliente;
    }

    private Dispositivo DispositivoLibre() {
        for (Dispositivo dis : this.listaDispositivos) {
            if (dis.getCliente() == null) {
                return dis;
            }
        }
        return null;
    }

    public void logOutCliente(Cliente cliente) {
        if (cliente != null) {
            cliente.setServicio(null);
            dispoCliente(cliente).setCliente(null);
        }
    }

    private Dispositivo dispoCliente(Cliente cliente) {
        for (Dispositivo dis : this.listaDispositivos) {
            if (dis.getCliente().getNumeroCliente() == cliente.getNumeroCliente()) {
                dis.setCliente(null);
                return dis;
            }
        }
        return null;
    }

    public Gestor loginGestor(String usuario, String password) throws RestaurantException {//Revisar xq tengo que colocar el "throws RestaurantException aca
        Gestor gestor = (Gestor) this.buscarUsuario(usuario, password, listaGestor);
        if (gestor != null) {
            if (!gestor.getEsaLogueado()) {
                gestor.setEsaLogueado(true);
                return gestor;
            } else {
                throw new RestaurantException("Acceso denegado. El usuario ya esta logueado");
            }
        } else {
            throw new RestaurantException("Credenciales incorrectas.");
        }
    }

    public void logOutGestor(Gestor gestor) {
        gestor.setEsaLogueado(false);
    }

    private Usuario buscarUsuario(String usu, String pass, ArrayList lista) {
        Usuario usuBus;
        for (Object obj : lista) {
            usuBus = (Usuario) obj;
            if (usuBus.getUsuario().equals(usu) && usuBus.getPassword().equals(pass)) {
                return usuBus;
            }
        }
        return null;
    }

    public void AgregarClitenteTipo(ClienteTipo ct) {
        listaclientetipos.add(ct);
    }

    public void AgregarCliente(String usuario, String nombreCompleto, String password, ClienteTipo clienteTipo) {
        Cliente clietneNuevo = new Cliente(usuario, nombreCompleto, password, clienteTipo);
        listaCliente.add(clietneNuevo);
    }

    public void AgregarGestor(String usuario, String nombreCompleto, String password, UnidadProcesadora up) {
        Gestor gestorNuevo = new Gestor(usuario, nombreCompleto, password, up);
        listaGestor.add(gestorNuevo);
    }

    public void AgregarDispositivo(int numero) {
        Dispositivo dispositivoNuevo = new Dispositivo(numero);
        this.listaDispositivos.add(dispositivoNuevo);
    }
}
