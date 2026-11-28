package ec.edu.uagraria.fitosanitario.dominio;

import ec.edu.uagraria.fitosanitario.alertas.*;
import ec.edu.uagraria.fitosanitario.reglas.Reglas;   // ← faltaba este import

public class DemoAlertas {
    public static void main(String[] args) {
        MotorAlertas motor = new MotorAlertas();
        motor.agregarRegla(Reglas.focoSevero());
        motor.agregarRegla(Reglas.incidenciaAlta());
        motor.agregarRegla(Reglas.reincidencia());

        motor.suscribir(new ObservadorConsola());
        motor.suscribir(new ObservadorBitacora());

        // Los metodos se llaman cambiar... (no setUmbral...)
        Configuracion.INSTANCIA.cambiarSeveridadMaxima(10.0);
        Configuracion.INSTANCIA.cambiarIncidenciaMaxima(30.0);
        Configuracion.INSTANCIA.cambiarFocosTrasTratamiento(2);

        // motor.procesar() recibe una Lectura, no un record suelto
        motor.procesar(new Lectura(Magnitud.SEVERIDAD_FOCO, "F-01", 15.0));
        motor.procesar(new Lectura(Magnitud.INCIDENCIA_PARCELA, "P-01", 40.0));
    }
}