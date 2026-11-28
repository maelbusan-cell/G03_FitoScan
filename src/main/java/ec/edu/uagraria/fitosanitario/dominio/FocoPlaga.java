package ec.edu.uagraria.fitosanitario.dominio;

public record FocoPlaga(String codigo, String nombre, double severidad)
        implements Producto {
    public FocoPlaga {
        if (severidad <= 0)
            throw new IllegalArgumentException("La severidad debe ser mayor que cero");
    }
}