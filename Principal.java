import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Principal {

    private static final Scanner sc = new Scanner(System.in);
    private static final Gimnasio gimnasio = new Gimnasio();

    public static void main(String[] args) {
        precargarDatosEjemplo(); 

        boolean salir = false;
        do {
            mostrarMenu();
            int opcion = leerEntero("Bienvenido al Gimasio Jittery");
            switch (opcion) {
                case 1: opcionAgregarMiembro(); break;
                case 2: opcionAgregarEntrenador(); break;
                case 3: opcionAgregarRutina(); break;
                case 4: opcionAsignarRutina(); break;
                case 5: listarMiembros(); break;
                case 6: listarEntrenadores(); break;
                case 7: listarRutinas(); break;
                case 8: reporteRutinaMasPopular(); break;
                case 9: reporteTotalRutinasActivas(); break;
                case 10: reporteEntrenadorConMasAlumnos(); break;
                case 0:
                    System.out.println("Saliendo del programa");
                    salir = true;
                    break;
                default:
                    System.out.println("Opcion no valida, Intenta de nuevo");
            }
        } while (!salir);
    }


    private static void mostrarMenu() {
        System.out.println("\nGimnasio");
        System.out.println("1. Registrar miembro");
        System.out.println("2. Registrar entrenador");
        System.out.println("3. Registrar rutina");
        System.out.println("4. Asignar rutina a miembro (con entrenador)");
        System.out.println("5. Listar miembros");
        System.out.println("6. Listar entrenadores");
        System.out.println("7. Listar rutinas");
        System.out.println("8. Reporte: Rutina con mas practicantes");
        System.out.println("9. Reporte: Numero total de rutinas activas");
        System.out.println("10. Reporte: Entrenador con mas alumnos");
        System.out.println("0. Salir");
    }

    private static String leerTexto(String prompt) {
        System.out.print(prompt);
        String linea = sc.nextLine();
        while (linea.trim().isEmpty()) {
            System.out.print("No puede estar vacio. " + prompt);
            linea = sc.nextLine();
        }
        return linea.trim();
    }

    private static int leerEntero(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextInt()) {
            System.out.print("Debe ser un numero entero. " + prompt);
            sc.next();
        }
        int val = sc.nextInt();
        sc.nextLine();
        return val;
    }

    private static boolean leerBooleanSiNo(String prompt) {
        System.out.print(prompt + " (s/n): ");
        String r = sc.nextLine().trim().toLowerCase();
        while (!r.equals("s") && !r.equals("n")) {
            System.out.print("Responde 's' o 'n'. " + prompt + " (s/n): ");
            r = sc.nextLine().trim().toLowerCase();
        }
        return r.equals("s");
    }


    private static void opcionAgregarMiembro() {
        System.out.println("\nRegistrar miembro");
        System.out.println("Vas a registrar un nuevo MIEMBRO. Ingresa los siguientes datos:");
        System.out.println("  1) Nombre completo");
        System.out.println("  2) Documento de identidad");
        System.out.println("  3) Numero de telefono");
        String nombre = leerTexto("\nNombre: ");
        String documento = leerTexto("Documento: ");
        String telefono = leerTexto("Telefono: ");
        Miembro m = gimnasio.agregarMiembro(nombre, documento, telefono);
        System.out.println("Miembro creado con ID " + m.getIdMiembro());
    }

    private static void opcionAgregarEntrenador() {
        System.out.println("\nRegistrar entrenador");
        System.out.println("Vas a registrar un nuevo ENTRENADOR. Ingresa los siguientes datos:");
        System.out.println("  1) Nombre completo");
        System.out.println("  2) Documento de identidad");
        System.out.println("  3) Numero de telefono");
        System.out.println("  4) Especialidad (p. ej. Fuerza, Cardio, HIIT)");
        String nombre = leerTexto("\nNombre: ");
        String documento = leerTexto("Documento: ");
        String telefono = leerTexto("Telefono: ");
        String especialidad = leerTexto("Especialidad: ");
        Entrenador e = gimnasio.agregarEntrenador(nombre, documento, telefono, especialidad);
        System.out.println("Entrenador creado con ID " + e.getIdEntrenador());
    }

    private static void opcionAgregarRutina() {
        System.out.println("\nRegistrar rutina");
        System.out.println("Vas a registrar una nueva RUTINA. Ingresa los siguientes datos:");
        System.out.println("  1) Nombre de la rutina");
        System.out.println("  2) Nivel (Basico / Intermedio / Avanzado)");
        System.out.println("  3) Esta activa? (s/n)");
        String nombre = leerTexto("\nNombre de la rutina: ");
        String nivel = leerTexto("Nivel (Basico/Intermedio/Avanzado): ");
        boolean activa = leerBooleanSiNo("Rutina activa?");
        Rutina r = gimnasio.agregarRutina(nombre, nivel, activa);
        System.out.println("Rutina creada con ID " + r.getIdRutina());
    }

    private static void opcionAsignarRutina() {
        System.out.println("\nAsignar rutina a miembro");
        System.out.println("Vas a crear una ASIGNACIÓN. Necesitas:");
        System.out.println("  1) ID del miembro");
        System.out.println("  2) ID de la rutina");
        System.out.println("  3) ID del entrenador");
        System.out.println("  4) Fecha de asignacion (formato YYYY-MM-DD)");
        System.out.println("  5) La asignacion queda activa? (s/n)");

        
        listarMiembros();
        int idM = leerEntero("\nID del miembro: ");
        listarRutinas();
        int idR = leerEntero("ID de la rutina: ");
        listarEntrenadores();
        int idE = leerEntero("ID del entrenador: ");
        String fecha = leerTexto("Fecha de asignacion (YYYY-MM-DD): ");
        boolean activa = leerBooleanSiNo("Asignacion activa?");
        Asignacion a = gimnasio.asignarRutina(idM, idR, idE, fecha, activa);
        if (a == null) {
            System.out.println("No se pudo crear la asignacion. Verifica que los IDs existan.");
        } else {
            System.out.println("Asignacion creada con ID " + a.getIdAsignacion());
        }
    }



    private static void listarMiembros() {
        System.out.println("\nMiembros");
        if (gimnasio.getMiembros().isEmpty()) {
            System.out.println("No hay miembros registrados.");
            return;
        }
        ArrayList<Miembro> copia = new ArrayList<>(gimnasio.getMiembros());
        copia.sort(Comparator.comparingInt(Miembro::getIdMiembro));
        for (Miembro m : copia) {
            System.out.println("ID: " + m.getIdMiembro() + " | " + m.getNombre() +
                    " | Doc: " + m.getDocumento() + " | Tel: " + m.getTelefono());
        }
    }

    private static void listarEntrenadores() {
        System.out.println("\nEntrenadores");
        if (gimnasio.getEntrenadores().isEmpty()) {
            System.out.println("No hay entrenadores registrados.");
            return;
        }
        ArrayList<Entrenador> copia = new ArrayList<>(gimnasio.getEntrenadores());
        copia.sort(Comparator.comparingInt(Entrenador::getIdEntrenador));
        for (Entrenador e : copia) {
            System.out.println("ID: " + e.getIdEntrenador() + " | " + e.getNombre() +
                    " | Doc: " + e.getDocumento() + " | Tel: " + e.getTelefono() +
                    " | Esp: " + e.getEspecialidad());
        }
    }

    private static void listarRutinas() {
        System.out.println("\nRutinas");
        if (gimnasio.getRutinas().isEmpty()) {
            System.out.println("No hay rutinas registradas.");
            return;
        }
        ArrayList<Rutina> copia = new ArrayList<>(gimnasio.getRutinas());
        copia.sort(Comparator.comparingInt(Rutina::getIdRutina));
        for (Rutina r : copia) {
            System.out.println("ID: " + r.getIdRutina() + " | " + r.getNombre() +
                    " | Nivel: " + r.getNivel() + " | Activa: " + (r.isActiva() ? "Sí" : "No"));
        }
    }


    private static void reporteRutinaMasPopular() {
        System.out.println("\nReporte: Rutina con mas practicantes (asignaciones activas)");
        Rutina top = gimnasio.rutinaMasPopular();
        if (top == null) {
            System.out.println("No hay datos suficientes (registra rutinas y asignaciones).");
        } else {
            int conteo = 0;
            for (Asignacion a : gimnasio.getAsignaciones()) {
                if (a.isActiva() && a.getRutina().getIdRutina() == top.getIdRutina()) conteo++;
            }
            System.out.println("Rutina: " + top.getNombre() + " (ID " + top.getIdRutina() + "), practicantes: " + conteo);
        }
    }

    private static void reporteTotalRutinasActivas() {
        System.out.println("\nReporte: Numero total de rutinas activas");
        int total = gimnasio.totalRutinasActivas();
        System.out.println("Total de rutinas activas: " + total);
    }

    private static void reporteEntrenadorConMasAlumnos() {
        System.out.println("\n-- Reporte: Entrenador con más alumnos (asignaciones activas) --");
        Entrenador e = gimnasio.entrenadorConMasAlumnos();
        if (e == null) {
            System.out.println("No hay datos suficientes (registra entrenadores y asignaciones).");
        } else {
            ArrayList<Integer> idsVistos = new ArrayList<>();
            for (Asignacion a : gimnasio.getAsignaciones()) {
                if (a.isActiva() && a.getEntrenador().getIdEntrenador() == e.getIdEntrenador()) {
                    int idM = a.getMiembro().getIdMiembro();
                    if (!contiene(idsVistos, idM)) idsVistos.add(idM);
                }
            }
            System.out.println("Entrenador: " + e.getNombre() + " (ID " + e.getIdEntrenador() + "), alumnos activos: " + idsVistos.size());
        }
    }

    private static boolean contiene(ArrayList<Integer> lista, int valor) {
        for (Integer v : lista) if (v != null && v == valor) return true;
        return false;
    }

    

    private static void precargarDatosEjemplo() {
        
        Entrenador e1 = gimnasio.agregarEntrenador("Juan Jose Mazariegos", "3080", "2391-0011", "Fuerza");
        Entrenador e2 = gimnasio.agregarEntrenador("Diego Ayala", "6920", "4020-2030", "Cardio");

        Miembro m1 = gimnasio.agregarMiembro("Rodrigo Navas", "1200", "5255-3001");
        Miembro m2 = gimnasio.agregarMiembro("Julio Ortiz", "9012", "5455-3032");
        Miembro m3 = gimnasio.agregarMiembro("Wilfred Orellana", "1003", "5555-3403");

        Rutina r1 = gimnasio.agregarRutina("Full Body Basico", "Basico", true);
        Rutina r2 = gimnasio.agregarRutina("HIIT THRUST", "Intermedio", true);
        Rutina r3 = gimnasio.agregarRutina("Fuerza Avanzada", "Avanzado", false);

        gimnasio.asignarRutina(m1.getIdMiembro(), r1.getIdRutina(), e1.getIdEntrenador(), "2025-08-01", true);
        gimnasio.asignarRutina(m2.getIdMiembro(), r1.getIdRutina(), e1.getIdEntrenador(), "2025-08-05", true);
        gimnasio.asignarRutina(m3.getIdMiembro(), r2.getIdRutina(), e2.getIdEntrenador(), "2025-08-10", true);
        gimnasio.asignarRutina(m2.getIdMiembro(), r2.getIdRutina(), e2.getIdEntrenador(), "2025-08-15", false);
    }
}
