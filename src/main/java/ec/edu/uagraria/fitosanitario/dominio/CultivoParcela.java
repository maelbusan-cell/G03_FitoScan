package ec.edu.uagraria.fitosanitario.dominio;

public record CultivoParcela(String codigo, String nombre, double hectareas)
        implements Producto {
    public CultivoParcela {                  // constructor compacto: valida
        if (hectareas <= 0)
            throw new IllegalArgumentException("Las hectareas deben ser mayores que cero");
    }
}