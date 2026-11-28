package ec.edu.uagraria.fitosanitario.servicio;

// Importamos los tres tipos de producto que usa el grupo G03 FitoScan.
import ec.edu.uagraria.fitosanitario.dominio.CultivoParcela;
import ec.edu.uagraria.fitosanitario.dominio.FocoPlaga;
import ec.edu.uagraria.fitosanitario.dominio.InsumoFitosanitario;

public class DemoTaller7 {
    public static void main(String[] args) {


        // Creamos el inventario donde se guardarán los productos.
        Inventario inventario = new Inventario();

        // Registramos un cultivo con su código, tipo, descripción y cantidad.
        inventario.registrar(new ItemInventario(
                "PAR-001",
                new CultivoParcela("PAR-001", "Maíz Norte", 12.5),
                "Parcela de maíz norte",
                12.5
        ));

        inventario.registrar(new ItemInventario(
                "FOC-001",
                new FocoPlaga("FOC-001", "Gusano cogollero", 3.0),
                "Foco de gusano cogollero",
                3.0
        ));

        inventario.registrar(new ItemInventario(
                "INS-001",
                new InsumoFitosanitario("INS-001", "Bioinsecticida", 25.0),
                "Litros de bioinsecticida",
                25.0
        ));

        inventario.registrar(new ItemInventario(
                "FOC-002",
                new FocoPlaga("FOC-002", "Pulgón", 1.5),
                "Foco de pulgón",
                1.5
        ));

        // Se repite FOC-001 para demostrar la eliminación de duplicados.
        inventario.registrar(new ItemInventario(
                "FOC-001",
                new FocoPlaga("FOC-001", "Gusano cogollero", 2.0),
                "Reingreso de monitoreo del foco",
                2.0
        ));

        System.out.println("Registros (List): "
                + inventario.registros().size());
        System.out.println("Códigos únicos (Set): "
                + inventario.codigosUnicos());
        System.out.println("Total por tipo (Map): "
                + inventario.totalPorTipo());

        System.out.println("Ordenados por cantidad (Comparator):");
        inventario.ordenadosPorCantidad().forEach(item ->
                System.out.printf(
                        "  %-8s %-23s %5.1f%n",
                        item.codigo(),
                        item.tipo().getClass().getSimpleName(),
                        item.cantidad()
                )
        );

        // En FitoScan la cola representa focos pendientes de tratamiento.
        for (ItemInventario item : inventario.registros()) {
            if (item.tipo() instanceof FocoPlaga) {
                inventario.encolarDespacho(item);
            }
        }

        System.out.println("Despacho (Deque): "
                + inventario.despacharSiguiente()
                .orElseThrow()
                .codigo()
                + " | pendientes: "
                + inventario.pendientesDespacho());
    }
}