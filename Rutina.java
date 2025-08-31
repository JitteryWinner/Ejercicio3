public class Rutina {
    private final int idRutina;
    private String nombre;
    private String nivel;   
    private boolean activa;

    public Rutina(int idRutina, String nombre, String nivel, boolean activa) {
        this.idRutina = idRutina;
        this.nombre = nombre;
        this.nivel = nivel;
        this.activa = activa;
    }

    public int getIdRutina() { return idRutina; }
    public String getNombre() { return nombre; }
    public String getNivel() { return nivel; }
    public boolean isActiva() { return activa; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setNivel(String nivel) { this.nivel = nivel; }
    public void setActiva(boolean activa) { this.activa = activa; }
}
