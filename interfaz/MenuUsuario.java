package interfaz;

import dao.ClienteDAO;
import modelo.Cliente;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;


public class MenuUsuario {

    private static final DateTimeFormatter FORMATO_FECHA =
        DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final ClienteDAO dao;
    private final Scanner    scanner;

    public MenuUsuario() {
        this.dao     = new ClienteDAO();
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        boolean continuar = true;
        while (continuar) {
            imprimirMenu();
            int opcion = leerEntero("Elige una opción: ");
            switch (opcion) {
                case 1  -> crearCliente();
                case 2  -> buscarClientePorId();
                case 3  -> listarClientes();
                case 4  -> actualizarCliente();
                case 5  -> registrarVisita();
                case 6  -> verVisitas();
                case 7  -> eliminarCliente();
                case 0  -> { continuar = false; System.out.println("¡Hasta luego!"); }
                default -> System.out.println("Opción no válida. Inténtalo de nuevo.");
            }
        }
    }

    private void crearCliente() {
        System.out.println("\n─── NUEVO CLIENTE ───");
        String nombre    = leerTexto("Nombre: ");
        String ap1       = leerTexto("Apellido 1: ");
        String ap2       = leerTexto("Apellido 2: ");
        String comercial = leerTexto("Comercial principal: ");
        long   idEmpresa = leerEntero("ID Empresa: ");

        Cliente c = new Cliente(nombre, ap1, ap2, comercial, idEmpresa);
        dao.crear(c);
        System.out.println("✔ Cliente creado correctamente. ID asignado: " + c.getId());
    }

    private void buscarClientePorId() {
        long id = leerEntero("\nID del cliente a buscar: ");
        Cliente c = dao.buscarPorId(id);
        if (c != null) {
            System.out.println("\n" + formatearCliente(c));
        } else {
            System.out.println("✘ No existe ningún cliente con ese ID.");
        }
    }

    private void listarClientes() {
        List<Cliente> lista = dao.listarTodos();
        if (lista.isEmpty()) {
            System.out.println("\nNo hay clientes registrados.");
        } else {
            System.out.println("\n─── LISTADO DE CLIENTES ─── (" + lista.size() + " registros)");
            lista.forEach(c -> System.out.println(formatearCliente(c)));
        }
    }

    private void actualizarCliente() {
        long id = leerEntero("\nID del cliente a actualizar: ");
        Cliente c = dao.buscarPorId(id);
        if (c == null) { System.out.println("✘ Cliente no encontrado."); return; }

        System.out.println("Datos actuales: " + formatearCliente(c));
        System.out.println("(Pulsa ENTER para conservar el valor actual)");

        String nombre = leerTextoOpcional("Nuevo nombre [" + c.getNombre() + "]: ");
        if (!nombre.isBlank()) c.setNombre(nombre);

        String ap1 = leerTextoOpcional("Nuevo apellido 1 [" + c.getApellido1() + "]: ");
        if (!ap1.isBlank()) c.setApellido1(ap1);

        String ap2 = leerTextoOpcional("Nuevo apellido 2 [" + c.getApellido2() + "]: ");
        if (!ap2.isBlank()) c.setApellido2(ap2);

        String comercial = leerTextoOpcional("Nuevo comercial [" + c.getComercialPrincipal() + "]: ");
        if (!comercial.isBlank()) c.setComercialPrincipal(comercial);

        dao.actualizar(c);
        System.out.println("✔ Cliente actualizado correctamente.");
    }

    private void registrarVisita() {
        long id = leerEntero("\nID del cliente al que añadir visita: ");
        LocalDate fecha = leerFecha("Fecha de visita (dd/MM/yyyy): ");
        Cliente c = dao.registrarVisita(id, fecha);
        if (c != null) {
            System.out.println("✔ Visita " + fecha.format(FORMATO_FECHA) +
                               " registrada para " + c.getNombre() + " " + c.getApellido1());
        } else {
            System.out.println("✘ Cliente no encontrado.");
        }
    }

    private void verVisitas() {
        long id = leerEntero("\nID del cliente: ");
        Cliente c = dao.buscarPorId(id);
        if (c == null) { System.out.println("✘ Cliente no encontrado."); return; }

        System.out.println("\nHistorial de visitas de " + c.getNombre() + " " + c.getApellido1() + ":");
        List<LocalDate> visitas = c.getVisitasRealizadas();
        if (visitas == null || visitas.isEmpty()) {
            System.out.println("  (Sin visitas registradas)");
        } else {
            visitas.stream()
                   .sorted()
                   .forEach(v -> System.out.println("  • " + v.format(FORMATO_FECHA)));
        }
    }

    private void eliminarCliente() {
        long id = leerEntero("\nID del cliente a eliminar: ");
        System.out.print("¿Confirmas la eliminación? (s/n): ");
        String resp = scanner.nextLine().trim().toLowerCase();
        if (resp.equals("s")) {
            boolean ok = dao.eliminar(id);
            System.out.println(ok ? "✔ Cliente eliminado." : "✘ Cliente no encontrado.");
        } else {
            System.out.println("Operación cancelada.");
        }
    }

    // ──────────────────────────────────────────────────────────
    // Helpers de lectura
    // ──────────────────────────────────────────────────────────

    private void imprimirMenu() {
        System.out.println("""

                ╔══════════════════════════════════╗
                ║    GESTIÓN DE CLIENTES - MENÚ    ║
                ╠══════════════════════════════════╣
                ║  1. Crear cliente                ║
                ║  2. Buscar cliente por ID        ║
                ║  3. Listar todos los clientes    ║
                ║  4. Actualizar cliente           ║
                ║  5. Registrar visita             ║
                ║  6. Ver historial de visitas     ║
                ║  7. Eliminar cliente             ║
                ║  0. Salir                        ║
                ╚══════════════════════════════════╝""");
    }

    private String leerTexto(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private String leerTextoOpcional(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private int leerEntero(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int v = Integer.parseInt(scanner.nextLine().trim());
                return v;
            } catch (NumberFormatException e) {
                System.out.println("  ⚠ Introduce un número entero válido.");
            }
        }
    }

    private LocalDate leerFecha(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return LocalDate.parse(scanner.nextLine().trim(), FORMATO_FECHA);
            } catch (DateTimeParseException e) {
                System.out.println("  ⚠ Formato incorrecto. Usa dd/MM/yyyy (p. ej. 15/03/2026).");
            }
        }
    }

    private String formatearCliente(Cliente c) {
        return String.format(
            "ID: %-4d | %-12s %-12s %-12s | Comercial: %-12s | Empresa: %d | Visitas: %d",
            c.getId(), c.getNombre(), c.getApellido1(), c.getApellido2(),
            c.getComercialPrincipal(), c.getIdEmpresa(),
            c.getVisitasRealizadas() == null ? 0 : c.getVisitasRealizadas().size());
    }

	public static int mostrarMenu() {
		// TODO Auto-generated method stub
		return 0;
	}
}