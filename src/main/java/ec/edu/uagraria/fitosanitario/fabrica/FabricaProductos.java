package ec.edu.uagraria.fitosanitario.fabrica;

import ec.edu.uagraria.fitosanitario.dominio.CultivoParcela;
import ec.edu.uagraria.fitosanitario.dominio.FocoPlaga;
import ec.edu.uagraria.fitosanitario.dominio.InsumoFitosanitario;
import ec.edu.uagraria.fitosanitario.dominio.Producto;
import ec.edu.uagraria.fitosanitario.dominio.TipoProducto;
import ec.edu.uagraria.fitosanitario.dominio.Trazable;

public final class FabricaProductos {
    private static int secuencia = 0;
    private FabricaProductos() { }            // sin instancias: solo metodos estaticos

    public static Producto crear(TipoProducto tipo, String nombre, double cant) {
        String codigo = Trazable.generarCodigo(tipo.prefijo(), ++secuencia);
        return switch (tipo) {                // exhaustivo, sin default
            case CULTIVO_PARCELA      -> new CultivoParcela(codigo, nombre, cant);
            case FOCO_PLAGA           -> new FocoPlaga(codigo, nombre, cant);
            case INSUMO_FITOSANITARIO -> new InsumoFitosanitario(codigo, nombre, cant);
        };
    }
}
