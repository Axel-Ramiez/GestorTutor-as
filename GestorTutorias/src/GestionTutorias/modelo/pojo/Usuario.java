package GestionTutorias.modelo.pojo;

public class Usuario {
    private int idUsuario;
    private String matricula;
    private String nombreCompleto;
    private int idRol;
    private String nombreRol;

  
    public Usuario() {
    
    }

    public Usuario(int idUsuario, String matricula, String nombreCompleto, int idRol, String nombreRol) {
        this.idUsuario = idUsuario;
        this.matricula = matricula;
        this.nombreCompleto = nombreCompleto;
        this.idRol = idRol;
        this.nombreRol = nombreRol;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public int getIdRol() {
        return idRol;
    }

    public void setIdRol(int idRol) {
        this.idRol = idRol;
    }

    public String getNombreRol() {
        return nombreRol;
    }

    public void setNombreRol(String nombreRol) {
        this.nombreRol = nombreRol;
    }

   @Override
    public String toString() {
        return nombreCompleto;
    }
}
