package ec.edu.uagraria.fitosanitario.reglas;

import java.util.Optional;
import ec.edu.uagraria.fitosanitario.alertas.Alerta;
import ec.edu.uagraria.fitosanitario.alertas.Configuracion;
import ec.edu.uagraria.fitosanitario.alertas.ReglaAlerta;
import ec.edu.uagraria.fitosanitario.alertas.TipoAlerta;
import ec.edu.uagraria.fitosanitario.dominio.Lectura;
import ec.edu.uagraria.fitosanitario.dominio.Magnitud;

// Las tres alertas del tema, cada una como regla aparte (Strategy del Taller 3)
public final class Reglas {
    private Reglas() { }

    public static ReglaAlerta focoSevero() {
        return l -> {
            double umbral = Configuracion.INSTANCIA.severidadMaxima();
            boolean aplica = l.magnitud() == Magnitud.SEVERIDAD_FOCO;
            if (aplica && l.valor() > umbral)
                return Optional.of(new Alerta(TipoAlerta.FOCO_SEVERO, l.codigoOrigen(),
                        "Severidad " + l.valor() + " supera el maximo " + umbral));
            return Optional.empty();
        };
    }

    public static ReglaAlerta incidenciaAlta() {
        return l -> {
            double umbral = Configuracion.INSTANCIA.incidenciaMaxima();
            boolean aplica = l.magnitud() == Magnitud.INCIDENCIA_PARCELA;
            if (aplica && l.valor() > umbral)
                return Optional.of(new Alerta(TipoAlerta.INCIDENCIA_ALTA, l.codigoOrigen(),
                        "Incidencia " + l.valor() + "% supera el maximo " + umbral + "%"));
            return Optional.empty();
        };
    }

    public static ReglaAlerta reincidencia() {
        return l -> {
            double umbral = Configuracion.INSTANCIA.focosTrasTratamiento();
            boolean aplica = l.magnitud() == Magnitud.FOCOS_TRAS_TRATAMIENTO;
            if (aplica && l.valor() > umbral)
                return Optional.of(new Alerta(TipoAlerta.REINCIDENCIA, l.codigoOrigen(),
                        l.valor() + " focos tras tratamiento (maximo " + umbral + ")"));
            return Optional.empty();
        };
    }
}