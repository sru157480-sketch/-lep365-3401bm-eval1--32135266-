public class Revista extends Material {
    private int numero;
    private String periodicidad;

    public Revista(String codigo, String titulo, int año, int numero, String periodicidad) {
        super(codigo, titulo, año);
        this.numero = numero;
        this.periodicidad = periodicidad;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getPeriodicidad() {
        return periodicidad;
    }

    public void setPeriodicidad(String periodicidad) {
        this.periodicidad = periodicidad;
    }

    @Override
    public String tipo() {
        return "Revista";
    }

    @Override
    public String ficha() {
        return String.format(
                "[%s] Codigo: %s | Titulo: %s | Año: %d | Numero: %d | Periodicidad: %s | Estado: No prestable",
                tipo(), getCodigo(), getTitulo(), getAño(), numero, periodicidad);
    }
}
