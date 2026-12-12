import java.util.Scanner;

public class App {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final Biblioteca BIBLIOTECA = new Biblioteca();

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opcion: ");
            procesarOpcion(opcion);
        } while (opcion != 0);

        System.out.println("Gracias por usar Biblioteca LEP365. ¡Hasta luego!");
        SCANNER.close();
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("==== BIBLIOTECA LEP365 ====");
        System.out.println("1. Registrar material");
        System.out.println("2. Listar materiales");
        System.out.println("3. Buscar por código");
        System.out.println("4. Actualizar material");
        System.out.println("5. Eliminar material");
        System.out.println("6. Prestar material");
        System.out.println("7. Devolver material");
        System.out.println("0. Salir");
    }

    private static void procesarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                registrarMaterial();
                break;
            case 2:
                listarMateriales();
                break;
            case 3:
                buscarMaterial();
                break;
            case 4:
                actualizarMaterial();
                break;
            case 5:
                eliminarMaterial();
                break;
            case 6:
                prestarMaterial();
                break;
            case 7:
                devolverMaterial();
                break;
            case 0:
                // Salir: el mensaje se muestra en main.
                break;
            default:
                System.out.println("Opcion invalida. Intente de nuevo.");
                break;
        }
    }

    private static void registrarMaterial() {
        if (BIBLIOTECA.getCantidad() >= BIBLIOTECA.getCapacidadMaxima()) {
            System.out.println("No se pueden registrar mas materiales. Capacidad maxima alcanzada (50).");
            return;
        }

        System.out.println("Tipo de material a registrar:");
        System.out.println("1. Libro");
        System.out.println("2. Revista");
        int tipo = leerEntero("Seleccione el tipo: ");

        if (tipo != 1 && tipo != 2) {
            System.out.println("Tipo invalido. Debe seleccionar 1 (Libro) o 2 (Revista).");
            return;
        }

        String codigo = leerTextoNoVacio("Codigo: ");
        if (BIBLIOTECA.buscar(codigo) != null) {
            System.out.println("Ya existe un material con ese codigo. No se puede duplicar.");
            return;
        }

        String titulo = leerTextoNoVacio("Titulo: ");
        int año = leerEnteroPositivo("Año: ");

        Material material;
        if (tipo == 1) {
            String autor = leerTextoNoVacio("Autor: ");
            int paginas = leerEnteroPositivo("Numero de paginas: ");
            material = new Libro(codigo, titulo, año, autor, paginas);
        } else {
            int numero = leerEnteroPositivo("Numero de la revista: ");
            String periodicidad = leerTextoNoVacio("Periodicidad (ej. Mensual): ");
            material = new Revista(codigo, titulo, año, numero, periodicidad);
        }

        boolean registrado = BIBLIOTECA.registrar(material);
        if (registrado) {
            System.out.printf("Material registrado correctamente. Total registrados: %d/%d%n",
                    BIBLIOTECA.getCantidad(), BIBLIOTECA.getCapacidadMaxima());
        } else {
            System.out.println("No se pudo registrar el material.");
        }
    }

    private static void listarMateriales() {
        System.out.println();
        System.out.println("---- LISTADO DE MATERIALES ----");
        BIBLIOTECA.listar();
    }

    private static void buscarMaterial() {
        String codigo = leerTextoNoVacio("Ingrese el codigo a buscar: ");
        Material material = BIBLIOTECA.buscar(codigo);
        if (material == null) {
            System.out.println("No se encontro ningun material con ese codigo.");
            return;
        }
        System.out.println("Material encontrado:");
        System.out.println(material.ficha());
    }

    private static void actualizarMaterial() {
        String codigo = leerTextoNoVacio("Ingrese el codigo del material a actualizar: ");
        Material material = BIBLIOTECA.buscar(codigo);
        if (material == null) {
            System.out.println("No se encontro ningun material con ese codigo.");
            return;
        }

        System.out.println("Material actual:");
        System.out.println(material.ficha());

        String nuevoTitulo = leerTextoNoVacio("Nuevo titulo: ");
        int nuevoAño = leerEnteroPositivo("Nuevo año: ");

        boolean actualizado = BIBLIOTECA.actualizar(codigo, nuevoTitulo, nuevoAño);
        if (actualizado) {
            System.out.println("Material actualizado correctamente.");
            System.out.println(BIBLIOTECA.buscar(codigo).ficha());
        } else {
            System.out.println("No se pudo actualizar el material.");
        }
    }

    private static void eliminarMaterial() {
        String codigo = leerTextoNoVacio("Ingrese el codigo del material a eliminar: ");
        Material material = BIBLIOTECA.buscar(codigo);
        if (material == null) {
            System.out.println("No se encontro ningun material con ese codigo.");
            return;
        }

        System.out.println("Material a eliminar:");
        System.out.println(material.ficha());

        String confirmacion = leerTextoNoVacio("¿Confirma la eliminación? (s/n): ");
        if (confirmacion.equalsIgnoreCase("s")) {
            boolean eliminado = BIBLIOTECA.eliminar(codigo);
            if (eliminado) {
                System.out.println("Material eliminado correctamente.");
            } else {
                System.out.println("No se pudo eliminar el material.");
            }
        } else {
            System.out.println("Operacion cancelada.");
        }
    }

    private static void prestarMaterial() {
        String codigo = leerTextoNoVacio("Ingrese el codigo del material a prestar: ");
        Material material = BIBLIOTECA.buscar(codigo);
        if (material == null) {
            System.out.println("No se encontro ningun material con ese codigo.");
            return;
        }

        if (!(material instanceof Prestable)) {
            System.out.println("Las revistas no son prestables.");
            return;
        }

        Prestable prestable = (Prestable) material;
        if (!prestable.estaDisponible()) {
            System.out.println("El libro ya se encuentra prestado.");
            return;
        }

        boolean prestado = prestable.prestar();
        if (prestado) {
            System.out.println("Prestamo realizado con exito.");
            System.out.println(material.ficha());
        } else {
            System.out.println("No se pudo realizar el prestamo.");
        }
    }

    private static void devolverMaterial() {
        String codigo = leerTextoNoVacio("Ingrese el codigo del material a devolver: ");
        Material material = BIBLIOTECA.buscar(codigo);
        if (material == null) {
            System.out.println("No se encontro ningun material con ese codigo.");
            return;
        }

        if (!(material instanceof Prestable)) {
            System.out.println("Las revistas no son prestables y no requieren devolucion.");
            return;
        }

        Prestable prestable = (Prestable) material;
        if (prestable.estaDisponible()) {
            System.out.println("El libro ya esta disponible, no se puede devolver.");
            return;
        }

        boolean devuelto = prestable.devolver();
        if (devuelto) {
            System.out.println("Devolucion realizada con exito.");
            System.out.println(material.ficha());
        } else {
            System.out.println("No se pudo realizar la devolucion.");
        }
    }

    private static String leerTextoNoVacio(String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = SCANNER.nextLine().trim();
            if (texto.isEmpty()) {
                System.out.println("El valor no puede estar vacio. Intente de nuevo.");
            }
        } while (texto.isEmpty());
        return texto;
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = SCANNER.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Debe ingresar un numero entero.");
            }
        }
    }

    private static int leerEnteroPositivo(String mensaje) {
        int valor;
        do {
            valor = leerEntero(mensaje);
            if (valor <= 0) {
                System.out.println("El valor debe ser mayor que cero.");
            }
        } while (valor <= 0);
        return valor;
    }
}
