package ec.edu.uagraria.fitosanitario.alertas;

import java.util.Optional;
import ec.edu.uagraria.fitosanitario.dominio.Lectura;

@FunctionalInterface
public interface ReglaAlerta {
    Optional<Alerta> evaluar(Lectura lectura);
}