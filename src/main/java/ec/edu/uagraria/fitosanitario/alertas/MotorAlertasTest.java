package ec.edu.uagraria.fitosanitario.alertas;

import ec.edu.uagraria.fitosanitario.dominio.Lectura;
import ec.edu.uagraria.fitosanitario.dominio.Magnitud;
import ec.edu.uagraria.fitosanitario.reglas.Reglas;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

class MotorAlertasTest {

    @BeforeEach
    void umbralesPorDefecto() {
        Configuracion.INSTANCIA.cambiarSeveridadMaxima(2.0);
        Configuracion.INSTANCIA.cambiarIncidenciaMaxima(15.0);
        Configuracion.INSTANCIA.cambiarFocosTrasTratamiento(0.0);
    }

    @Test
    @DisplayName("El motor notifica a todos los observadores")
    void motorNotificaATodos() {
        MotorAlertas motor = new MotorAlertas();
        motor.agregarRegla(Reglas.focoSevero());
        List<Alerta> a = new ArrayList<>(), b = new ArrayList<>();
        motor.suscribir(a::add);
        motor.suscribir(b::add);
        assertEquals(1, motor.procesar(new Lectura(Magnitud.SEVERIDAD_FOCO, "FOC-0007", 3.0)));
        assertEquals(1, a.size());
        assertEquals(1, b.size());
    }

    @Test
    @DisplayName("Una lectura sin alerta no publica nada")
    void lecturaSinAlerta() {
        MotorAlertas motor = new MotorAlertas();
        motor.agregarRegla(Reglas.focoSevero());
        List<Alerta> a = new ArrayList<>();
        motor.suscribir(alerta -> fail("No deberia notificar"));
        assertEquals(0, motor.procesar(new Lectura(Magnitud.SEVERIDAD_FOCO, "FOC-0007", 1.0)));
        assertTrue(a.isEmpty());
    }

    @Test
    @DisplayName("Las tres reglas conviven en el mismo motor")
    void motorConTresReglas() {
        MotorAlertas motor = new MotorAlertas();
        motor.agregarRegla(Reglas.focoSevero());
        motor.agregarRegla(Reglas.incidenciaAlta());
        motor.agregarRegla(Reglas.reincidencia());
        List<Alerta> bitacora = new ArrayList<>();
        motor.suscribir(bitacora::add);

        motor.procesar(new Lectura(Magnitud.SEVERIDAD_FOCO, "FOC-0007", 3.0));
        motor.procesar(new Lectura(Magnitud.INCIDENCIA_PARCELA, "PAR-0007", 22.5));
        motor.procesar(new Lectura(Magnitud.FOCOS_TRAS_TRATAMIENTO, "PAR-0003", 2.0));

        assertEquals(3, bitacora.size());
        assertEquals(TipoAlerta.FOCO_SEVERO, bitacora.get(0).tipo());
        assertEquals(TipoAlerta.INCIDENCIA_ALTA, bitacora.get(1).tipo());
        assertEquals(TipoAlerta.REINCIDENCIA, bitacora.get(2).tipo());
    }

    @Test
    @DisplayName("Umbral configurable: al subirlo la alerta deja de salir")
    void umbralConfigurable() {
        Configuracion.INSTANCIA.cambiarSeveridadMaxima(4.0);
        MotorAlertas motor = new MotorAlertas();
        motor.agregarRegla(Reglas.focoSevero());
        List<Alerta> a = new ArrayList<>();
        motor.suscribir(a::add);
        assertEquals(0, motor.procesar(new Lectura(Magnitud.SEVERIDAD_FOCO, "FOC-0007", 3.0)));
        assertTrue(a.isEmpty());
    }
}