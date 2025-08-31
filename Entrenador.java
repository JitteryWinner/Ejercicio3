public class Entrenador extends Persona {
    private final int idEntrenador;
    private String especialidad;

    public Entrenador(int idEntrenador, String nombre, String documento, String telefono, String especialidad) {
        super(nombre, documento, telefono);
        this.idEntrenador = idEntrenador;
        this.especialidad = especialidad;
    }

    public int getIdEntrenador() { return idEntrenador; }
    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
}
