package ec.edu.uagraria.fitosanitario;

import java.util.ArrayList;
import java.util.List;
import ec.edu.uagraria.fitosanitario.alertas.Alerta;
import ec.edu.uagraria.fitosanitario.alertas.Configuracion;
import ec.edu.uagraria.fitosanitario.alertas.MotorAlertas;
import ec.edu.uagraria.fitosanitario.alertas.ObservadorConsola;
import ec.edu.uagraria.fitosanitario.dominio.Lectura;
import ec.edu.uagraria.fitosanitario.dominio.Magnitud;
import ec.edu.uagraria.fitosanitario.dominio.Producto;
import ec.edu.uagraria.fitosanitario.dominio.TipoProducto;
import ec.edu.uagraria.fitosanitario.fabrica.FabricaProductos;
import ec.edu.uagraria.fitosanitario.reglas.Reglas;

public class Main {
    public static void main(String[] args) {
        // ===== 1. FABRICA EN USO (sin new dispersos) =====
        System.out.println("=== FABRICA DE PRODUCTOS ===");
        Producto parcela = FabricaProductos.crear(TipoProducto.CULTIVO_PARCELA, "Cacao CCN-51", 12.5);
        Producto foco = FabricaProductos.crear(TipoProducto.FOCO_PLAGA, "Monilia", 3.0);
        Producto insumo = FabricaProductos.crear(TipoProducto.INSUMO_FITOSANITARIO, "Cipermetrina", 500.0);
        for (Producto p : List.of(parcela, foco, insumo))
            System.out.println(p.getClass().getSimpleName() + " " + p.codigo() + " | " + p.nombre());

        // ===== 2. MOTOR CON LAS TRES REGLAS Y DOS OBSERVADORES =====
        MotorAlertas motor = new MotorAlertas();
        motor.agregarRegla(Reglas.focoSevero());
        motor.agregarRegla(Reglas.incidenciaAlta());
        motor.agregarRegla(Reglas.reincidencia());

        motor.suscribir(new ObservadorConsola());   // observador 1: consola
        List<Alerta> bitacora = new ArrayList<>();
        motor.suscribir(bitacora::add);             // observador 2: bitacora en memoria

        // ===== 3. LECTURAS: DISPARO Y CASO LIMITE DE CADA ALERTA =====
        System.out.println("\n=== PROCESAMIENTO DE LECTURAS ===");
        int n1 = motor.procesar(new Lectura(Magnitud.SEVERIDAD_FOCO, "FOC-0007", 3.0));          // dispara
        int n2 = motor.procesar(new Lectura(Magnitud.SEVERIDAD_FOCO, "FOC-0007", 2.0));          // umbral exacto: no
        int n3 = motor.procesar(new Lectura(Magnitud.INCIDENCIA_PARCELA, "PAR-0007", 22.5));     // dispara
        int n4 = motor.procesar(new Lectura(Magnitud.INCIDENCIA_PARCELA, "PAR-0007", 15.0));     // umbral exacto: no
        int n5 = motor.procesar(new Lectura(Magnitud.FOCOS_TRAS_TRATAMIENTO, "PAR-0003", 2.0));  // dispara
        int n6 = motor.procesar(new Lectura(Magnitud.FOCOS_TRAS_TRATAMIENTO, "PAR-0003", 0.0));  // umbral exacto: no
        System.out.println("Publicadas -> FOCO_SEVERO: " + n1 + " (limite: " + n2 + ")"
                + " | INCIDENCIA_ALTA: " + n3 + " (limite: " + n4 + ")"
                + " | REINCIDENCIA: " + n5 + " (limite: " + n6 + ")");

        // ===== 4. SINGLETON: CAMBIAR UN UMBRAL EN VIVO =====
        System.out.println("\n=== CAMBIO DE UMBRAL (Singleton) ===");
        System.out.println("severidadMaxima antes: " + Configuracion.INSTANCIA.severidadMaxima());
        Configuracion.INSTANCIA.cambiarSeveridadMaxima(4.0);
        int n7 = motor.procesar(new Lectura(Magnitud.SEVERIDAD_FOCO, "FOC-0009", 3.0)); // ya no dispara
        System.out.println("severidadMaxima ahora: " + Configuracion.INSTANCIA.severidadMaxima()
                + " -> alertas con severidad 3.0: " + n7);
        Configuracion.INSTANCIA.cambiarSeveridadMaxima(2.0);   // restaurar

        // ===== 5. BITACORA (observador 2) =====
        System.out.println("\n=== BITACORA (" + bitacora.size() + " alertas) ===");
        bitacora.forEach(a -> System.out.println(a.tipo() + " | " + a.codigoOrigen() + " | " + a.detalle()));
    }
}