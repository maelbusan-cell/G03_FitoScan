package ec.edu.uagraria.fitosanitario.dominio;

public record InsumoFitosanitario(String codigo, String nombre, double dosis)
        implements Producto {
    public InsumoFitosanitario {
        if (dosis <= 0)
            throw new IllegalArgumentException("La dosis debe ser mayor que cero");
    }
}