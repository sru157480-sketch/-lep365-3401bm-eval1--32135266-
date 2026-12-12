public class Libro extends Material implements Prestable {
    private String autor;
    private int paginas;
    private boolean disponible;

    public Libro(String codigo, String titulo, int año, String autor, int paginas) {
        super(codigo, titulo, año);
        this.autor = autor;
        this.paginas = paginas;
        this.disponible = true;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getPaginas() {
        return paginas;
    }

    public void setPaginas(int paginas) {
        this.paginas = paginas;
    }

    @Override
    public String tipo() {
        return "Libro";
    }

    @Override
    public String ficha() {
        String estado = disponible ? "Disponible" : "Prestado";
        return String.format(
                "[%s] Codigo: %s | Titulo: %s | Año: %d | Autor: %s | Paginas: %d | Estado: %s",
                tipo(), getCodigo(), getTitulo(), getAño(), autor, paginas, estado);
    }

    @Override
    public boolean prestar() {
        if (!disponible) {
            return false;
        }
        disponible = false;
        return true;
    }

    @Override
    public boolean devolver() {
        if (disponible) {
            return false;
        }
        disponible = true;
        return true;
    }

    @Override
    public boolean estaDisponible() {
        return disponible;
    }
}
