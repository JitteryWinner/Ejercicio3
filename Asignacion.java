import java.util.Objects;

public class Asignacion {
    private final int idAsignacion;
    private final Miembro miembro;
    private final Rutina rutina;
    private final Entrenador entrenador;
    private final String fechaAsignacion;
    private boolean activa;

    public Asignacion(int idAsignacion, Miembro miembro, Rutina rutina, Entrenador entrenador, String fechaAsignacion, boolean activa) {
        this.idAsignacion = idAsignacion;
        this.miembro = Objects.requireNonNull(miembro);
        this.rutina = Objects.requireNonNull(rutina);
        this.entrenador = Objects.requireNonNull(entrenador);
        this.fechaAsignacion = fechaAsignacion;
        this.activa = activa;
    }

    public int getIdAsignacion() { return idAsignacion; }
    public Miembro getMiembro() { return miembro; }
    public Rutina getRutina() { return rutina; }
    public Entrenador getEntrenador() { return entrenador; }
    public String getFechaAsignacion() { return fechaAsignacion; }
    public boolean isActiva() { return activa; }
    public void setActiva(boolean activa) { this.activa = activa; }
}
