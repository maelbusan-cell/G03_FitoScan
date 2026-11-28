package ec.edu.uagraria.fitosanitario.fabrica;

import ec.edu.uagraria.fitosanitario.dominio.CultivoParcela;
import ec.edu.uagraria.fitosanitario.dominio.FocoPlaga;
import ec.edu.uagraria.fitosanitario.dominio.InsumoFitosanitario;
import ec.edu.uagraria.fitosanitario.dominio.Producto;
import ec.edu.uagraria.fitosanitario.dominio.TipoProducto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FabricaProductosTest {

    @Test
    @DisplayName("La fabrica crea un CultivoParcela con codigo PAR-")
    void creaCultivoParcela() {
        Producto p = FabricaProductos.crear(TipoProducto.CULTIVO_PARCELA, "Banano", 8.0);
        assertInstanceOf(CultivoParcela.class, p);
        assertTrue(p.codigo().startsWith("PAR-"));
        assertEquals("Banano", p.nombre());
    }

    @Test
    @DisplayName("La fabrica crea un FocoPlaga con codigo FOC-")
    void creaFocoPlaga() {
        Producto p = FabricaProductos.crear(TipoProducto.FOCO_PLAGA, "Sigatoka", 2.0);
        assertInstanceOf(FocoPlaga.class, p);
        assertTrue(p.codigo().startsWith("FOC-"));
    }

    @Test
    @DisplayName("La fabrica crea un InsumoFitosanitario con codigo INS-")
    void creaInsumo() {
        Producto p = FabricaProductos.crear(TipoProducto.INSUMO_FITOSANITARIO, "Azufre", 250.0);
        assertInstanceOf(InsumoFitosanitario.class, p);
        assertTrue(p.codigo().startsWith("INS-"));
    }

    @Test
    @DisplayName("Cantidad <= 0 es rechazada por el record")
    void validaCantidad() {
        assertThrows(IllegalArgumentException.class,
                () -> FabricaProductos.crear(TipoProducto.CULTIVO_PARCELA, "Arroz", 0));
    }
}