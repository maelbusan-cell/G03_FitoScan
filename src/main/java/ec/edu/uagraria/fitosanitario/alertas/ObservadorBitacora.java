package ec.edu.uagraria.fitosanitario.alertas;

import java.util.ArrayList;
import java.util.List;

public class ObservadorBitacora implements ObservadorAlertas {
    private final List<Alerta> bitacora = new ArrayList<>();

    @Override
    public void notificar(Alerta alerta) {
        bitacora.add(alerta);
    }

    public List<Alerta> getBitacora() { return bitacora; }
}
