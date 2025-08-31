public class Miembro extends Persona {
    private final int idMiembro;

    public Miembro(int idMiembro, String nombre, String documento, String telefono) {
        super(nombre, documento, telefono);
        this.idMiembro = idMiembro;
    }

    public int getIdMiembro() { return idMiembro; }
}
