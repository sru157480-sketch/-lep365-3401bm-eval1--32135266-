public class Biblioteca {
    private Material[] materiales;
    private int cantidad;
    private static final int CAPACIDAD_MAXIMA = 50;

    public Biblioteca() {
        materiales = new Material[CAPACIDAD_MAXIMA];
        cantidad = 0;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getCapacidadMaxima() {
        return CAPACIDAD_MAXIMA;
    }

    public Material[] getMateriales() {
        return materiales;
    }

    public boolean registrar(Material material) {
        if (cantidad >= CAPACIDAD_MAXIMA) {
            return false;
        }
        if (buscar(material.getCodigo()) != null) {
            return false;
        }
        materiales[cantidad] = material;
        cantidad++;
        return true;
    }

    public Material buscar(String codigo) {
        for (int i = 0; i < cantidad; i++) {
            if (materiales[i].getCodigo().equalsIgnoreCase(codigo)) {
                return materiales[i];
            }
        }
        return null;
    }

    public boolean actualizar(String codigo, String nuevoTitulo, int nuevoAño) {
        Material material = buscar(codigo);
        if (material == null) {
            return false;
        }
        material.setTitulo(nuevoTitulo);
        material.setAño(nuevoAño);
        return true;
    }

    public boolean eliminar(String codigo) {
        for (int i = 0; i < cantidad; i++) {
            if (materiales[i].getCodigo().equalsIgnoreCase(codigo)) {
                for (int j = i; j < cantidad - 1; j++) {
                    materiales[j] = materiales[j + 1];
                }
                materiales[cantidad - 1] = null;
                cantidad--;
                return true;
            }
        }
        return false;
    }

    public void listar() {
        if (cantidad == 0) {
            System.out.printf("No hay materiales registrados. Ocupacion: %.2f%%%n", 0.0);
            return;
        }
        double ocupacion = (cantidad * 100.0) / CAPACIDAD_MAXIMA;
        System.out.printf("Total de materiales: %d de %d (Ocupacion: %.2f%%)%n", cantidad, CAPACIDAD_MAXIMA, ocupacion);
        System.out.println("----------------------------------------");
        for (int i = 0; i < cantidad; i++) {
            System.out.printf("%d. %s%n", (i + 1), materiales[i].ficha());
        }
    }
}
