package ec.edu.uagraria.fitosanitario.servicio;

import ec.edu.uagraria.fitosanitario.dominio.Producto;
import java.util.Objects;

//registro del inventario de FitoScan
public record ItemInventario(
        String codigo,
        Producto tipo,
        String descripcion,
        double cantidad
) {

    // Constructor para validar los datos del registro.
    public ItemInventario {
        Objects.requireNonNull(codigo, "El código es obligatorio");
        Objects.requireNonNull(tipo, "El producto es obligatorio");
        Objects.requireNonNull(descripcion, "La descripción es obligatoria");

        // Evitamos registrar cantidades negativas.
        if (cantidad < 0) {
            throw new IllegalArgumentException(
                    "La cantidad no puede ser negativa"
            );
        }
    }
}