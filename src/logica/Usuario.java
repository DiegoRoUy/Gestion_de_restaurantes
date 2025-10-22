package logica;

public abstract class Usuario {

    private String usuario;
    private String nombreCompleto;
    private String password;

    public Usuario(String usuario, String nombreCompleto, String password) {
        this.usuario = usuario;
        this.nombreCompleto = nombreCompleto;
        this.password = password;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getPassword() {
        return password;
    }

    @Override
    public String toString() {
        return "Usuario{" + "usuario=" + usuario + ", nombreCompleto=" + nombreCompleto + '}';
    }

    public boolean Validar() {
        if (usuario == null || usuario.isBlank()) {
            return false;
        }
        if (nombreCompleto == null || nombreCompleto.isEmpty()) {
            return false;
        }
        if (password == null || password.isEmpty()) {
            return false;
        }
        return true;
    }
}
