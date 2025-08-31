import java.util.ArrayList;

public class Gimnasio {
    private final ArrayList<Miembro> miembros = new ArrayList<>();
    private final ArrayList<Entrenador> entrenadores = new ArrayList<>();
    private final ArrayList<Rutina> rutinas = new ArrayList<>();
    private final ArrayList<Asignacion> asignaciones = new ArrayList<>();

    private int seqMiembro = 1;
    private int seqEntrenador = 1;
    private int seqRutina = 1;
    private int seqAsignacion = 1;

    public Miembro agregarMiembro(String nombre, String documento, String telefono) {
        Miembro m = new Miembro(seqMiembro++, nombre, documento, telefono);
        miembros.add(m);
        return m;
    }

    public Entrenador agregarEntrenador(String nombre, String documento, String telefono, String especialidad) {
        Entrenador e = new Entrenador(seqEntrenador++, nombre, documento, telefono, especialidad);
        entrenadores.add(e);
        return e;
    }

    public Rutina agregarRutina(String nombre, String nivel, boolean activa) {
        Rutina r = new Rutina(seqRutina++, nombre, nivel, activa);
        rutinas.add(r);
        return r;
    }

    public Asignacion asignarRutina(int idMiembro, int idRutina, int idEntrenador, String fecha, boolean activa) {
        Miembro m = buscarMiembroPorId(idMiembro);
        Rutina r = buscarRutinaPorId(idRutina);
        Entrenador e = buscarEntrenadorPorId(idEntrenador);
        if (m == null || r == null || e == null) return null;
        Asignacion a = new Asignacion(seqAsignacion++, m, r, e, fecha, activa);
        asignaciones.add(a);
        return a;
    }

    public Miembro buscarMiembroPorId(int id) {
        for (Miembro m : miembros)
            if (m.getIdMiembro() == id) return m;
        return null;
    }

    public Entrenador buscarEntrenadorPorId(int id) {
        for (Entrenador e : entrenadores)
            if (e.getIdEntrenador() == id) return e;
        return null;
    }

    public Rutina buscarRutinaPorId(int id) {
        for (Rutina r : rutinas)
            if (r.getIdRutina() == id) return r;
        return null;
    }

    public ArrayList<Miembro> getMiembros() { return miembros; }
    public ArrayList<Entrenador> getEntrenadores() { return entrenadores; }
    public ArrayList<Rutina> getRutinas() { return rutinas; }
    public ArrayList<Asignacion> getAsignaciones() { return asignaciones; }

    public Rutina rutinaMasPopular() {
        int max = -1;
        Rutina mejor = null;
        for (Rutina r : rutinas) {
            int c = 0;
            for (Asignacion a : asignaciones) {
                if (a.isActiva() && a.getRutina().getIdRutina() == r.getIdRutina()) c++;
            }
            if (c > max) {
                max = c;
                mejor = r;
            }
        }
        return mejor;
    }

    public int totalRutinasActivas() {
        int total = 0;
        for (Rutina r : rutinas) if (r.isActiva()) total++;
        return total;
    }

    public Entrenador entrenadorConMasAlumnos() {
        int max = -1;
        Entrenador ganador = null;

        for (Entrenador e : entrenadores) {
            ArrayList<Integer> idsVistos = new ArrayList<>();
            for (Asignacion a : asignaciones) {
                if (a.isActiva() && a.getEntrenador().getIdEntrenador() == e.getIdEntrenador()) {
                    int idM = a.getMiembro().getIdMiembro();
                    if (!contiene(idsVistos, idM)) {
                        idsVistos.add(idM);
                    }
                }
            }
            int cantidad = idsVistos.size();
            if (cantidad > max) {
                max = cantidad;
                ganador = e;
            }
        }
        return ganador;
    }

    private boolean contiene(ArrayList<Integer> lista, int valor) {
        for (Integer v : lista) if (v != null && v == valor) return true;
        return false;
    }
}
