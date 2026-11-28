package ec.edu.uagraria.fitosanitario.reglas;

import ec.edu.uagraria.fitosanitario.alertas.Alerta;
import ec.edu.uagraria.fitosanitario.alertas.Configuracion;
import ec.edu.uagraria.fitosanitario.alertas.TipoAlerta;
import ec.edu.uagraria.fitosanitario.dominio.Lectura;
import ec.edu.uagraria.fitosanitario.dominio.Magnitud;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ReglasTest {

    @BeforeEach
    void umbralesPorDefecto() {   // el Singleton persiste entre pruebas: restaurar
        Configuracion.INSTANCIA.cambiarSeveridadMaxima(2.0);
        Configuracion.INSTANCIA.cambiarIncidenciaMaxima(15.0);
        Configuracion.INSTANCIA.cambiarFocosTrasTratamiento(0.0);
    }

    @Test
    @DisplayName("FOCO_SEVERO se dispara con severidad 3.0 > 2.0")
    void focoSeveroDispara() {
        Optional<Alerta> r = Reglas.focoSevero()
                .evaluar(new Lectura(Magnitud.SEVERIDAD_FOCO, "FOC-0007", 3.0));
        assertTrue(r.isPresent());
        assertEquals(TipoAlerta.FOCO_SEVERO, r.get().tipo());
        assertEquals("FOC-0007", r.get().codigoOrigen());
    }

    @Test
    @DisplayName("FOCO_SEVERO no se dispara en el umbral exacto 2.0")
    void focoSeveroNoDisparaEnElUmbral() {
        assertTrue(Reglas.focoSevero()
                .evaluar(new Lectura(Magnitud.SEVERIDAD_FOCO, "FOC-0007", 2.0)).isEmpty());
    }

    @Test
    @DisplayName("INCIDENCIA_ALTA se dispara con 22.5% > 15%")
    void incidenciaAltaDispara() {
        Optional<Alerta> r = Reglas.incidenciaAlta()
                .evaluar(new Lectura(Magnitud.INCIDENCIA_PARCELA, "PAR-0007", 22.5));
        assertTrue(r.isPresent());
        assertEquals(TipoAlerta.INCIDENCIA_ALTA, r.get().tipo());
    }

    @Test
    @DisplayName("INCIDENCIA_ALTA no se dispara en el umbral exacto 15%")
    void incidenciaAltaNoDisparaEnElUmbral() {
        assertTrue(Reglas.incidenciaAlta()
                .evaluar(new Lectura(Magnitud.INCIDENCIA_PARCELA, "PAR-0007", 15.0)).isEmpty());
    }

    @Test
    @DisplayName("REINCIDENCIA se dispara con 2 focos > 0")
    void reincidenciaDispara() {
        Optional<Alerta> r = Reglas.reincidencia()
                .evaluar(new Lectura(Magnitud.FOCOS_TRAS_TRATAMIENTO, "PAR-0003", 2.0));
        assertTrue(r.isPresent());
        assertEquals(TipoAlerta.REINCIDENCIA, r.get().tipo());
    }

    @Test
    @DisplayName("REINCIDENCIA no se dispara en el umbral exacto 0 focos")
    void reincidenciaNoDisparaEnElUmbral() {
        assertTrue(Reglas.reincidencia()
                .evaluar(new Lectura(Magnitud.FOCOS_TRAS_TRATAMIENTO, "PAR-0003", 0.0)).isEmpty());
    }

    @Test
    @DisplayName("Cada regla solo aplica a su magnitud")
    void reglaIgnoraOtraMagnitud() {
        assertTrue(Reglas.incidenciaAlta()
                .evaluar(new Lectura(Magnitud.SEVERIDAD_FOCO, "FOC-0010", 99.0)).isEmpty());
    }
}