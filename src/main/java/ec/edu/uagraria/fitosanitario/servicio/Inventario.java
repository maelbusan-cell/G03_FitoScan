package ec.edu.uagraria.fitosanitario.servicio;

import ec.edu.uagraria.fitosanitario.dominio.FocoPlaga;

import java.util.*;

/**
 * Administra los registros del inventario y la cola de focos
 * pendientes de tratamiento de FitoScan.
 */
public class Inventario {
    private final List<ItemInventario> registros = new ArrayList<>();
    private final Deque<ItemInventario> colaDespacho = new ArrayDeque<>();

    // List: registra en orden de llegada y permite códigos repetidos.
    public void registrar(ItemInventario item) {
        registros.add(Objects.requireNonNull(item));
    }

    // Set: devuelve códigos únicos ordenados alfabéticamente.
    public Set<String> codigosUnicos() {
        Set<String> codigos = new TreeSet<>();

        for (ItemInventario item : registros) {
            codigos.add(item.codigo());
        }

        return codigos;
    }

    // Map: suma las cantidades por tipo de producto.
    public Map<String, Double> totalPorTipo() {
        Map<String, Double> totales = new TreeMap<>();

        for (ItemInventario item : registros) {
            String tipo = item.tipo().getClass().getSimpleName();
            totales.merge(tipo, item.cantidad(), Double::sum);
        }

        return totales;
    }

    // Comparator: cantidad descendente y código ascendente.
    public List<ItemInventario> ordenadosPorCantidad() {
        List<ItemInventario> copia = new ArrayList<>(registros);

        copia.sort(
                Comparator.comparingDouble(ItemInventario::cantidad)
                        .reversed()
                        .thenComparing(ItemInventario::codigo)
        );

        return copia;
    }

    // Deque: agrega y atiende los productos en orden FIFO.
    public void encolarDespacho(ItemInventario item) {
        colaDespacho.offerLast(Objects.requireNonNull(item));
    }

    public Optional<ItemInventario> despacharSiguiente() {
        return Optional.ofNullable(colaDespacho.pollFirst());
    }

    public int pendientesDespacho() {
        return colaDespacho.size();
    }

    public List<ItemInventario> registros() {
        return List.copyOf(registros);
    }
}