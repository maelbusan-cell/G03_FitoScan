# G03 FitoScan — Taller 4: Refactorización SOLID con Factory y Observer

Sistema de alertas del dominio **FitoScan** (registro georreferenciado de plagas y
enfermedades foliares). El motor evalúa lecturas de campo y publica las tres alertas
del tema del grupo, aplicando los principios SOLID, el patrón **Factory** y el patrón
**Observer**, con umbrales centralizados en un **Singleton**.

- **Asignatura:** Programación 3 (Orientada a Objetos Avanzada) — Unidad 1, Semana 4
- **Paralelo:** 4SB ·
- **Rama:** `taller04-solid-alertas` → `main`
- **JDK:** 21 · **Pruebas:** JUnit 5.11.4 · **Build:** Maven

## Estructura

```
src/main/java/ec/edu/uagraria/fitosanitario/
├── dominio/    CultivoParcela, FocoPlaga, InsumoFitosanitario (records),
│               Producto, Trazable, TipoProducto, Lectura, Magnitud
├── fabrica/    FabricaProductos
├── reglas/     Reglas
└── alertas/    MotorAlertas, ReglaAlerta, ObservadorAlertas, ObservadorConsola,
                ObservadorBitacora, Alerta, TipoAlerta, Configuracion
src/test/java/  FabricaProductosTest, ReglasTest, MotorAlertasTest  (15 pruebas)
```

## 1. Tabla de diagnóstico

| # | Qué estaba mal | Dónde se corrigió | Principio |
|---|---|---|---|
| 1 | `Main` creaba los productos con `new` repartidos por todo el código; añadir un producto obligaba a tocar varios lugares | `FabricaProductos.crear(TipoProducto, ...)` con `switch` exhaustivo (sin `default`) | **O** (abierto/cerrado) · **S** |
| 2 | La lógica de las tres alertas estaba mezclada en un solo `if/else` dentro del motor | Una clase lambda distinta por alerta en `Reglas` (`focoSevero`, `incidenciaAlta`, `reincidencia`) | **S** (responsabilidad única) |
| 3 | Los umbrales estaban escritos dentro de cada regla; cambiarlos obligaba a editar y recompilar la regla | Todos los umbrales viven en el enum `Configuracion` (Singleton) | **D** (depende de abstracción) · **S** |
| 4 | El motor imprimía directamente en consola: no se podía cambiar el destino del aviso sin tocar el motor | Interfaz `ObservadorAlertas` + `ObservadorConsola` y `ObservadorBitacora` | **O** · **L** (libre de acoplamiento) |
| 5 | Añadir una alerta nueva exigía modificar el código que coordina el motor | `motor.agregarRegla(...)` y `motor.suscribir(...)` desde `Main` | **O** · **D** |
| 6 | Los productos no tenían un código de trazabilidad uniforme | Interfaz `Trazable` con `generarCodigo(...)` implementada por los tres records | **I** (interfaz segregada) |

## 2. Tabla SOLID

| Principio | Cómo se cumple en este taller | Evidencia en el código |
|---|---|---|
| **S — Responsabilidad única** | Cada clase cambia por un motivo distinto: `FabricaProductos` solo crea, `Reglas` solo evalúa, `MotorAlertas` solo coordina, los observadores solo notifican | Paquetes `fabrica`, `reglas`, `alertas`, `dominio` |
| **O — Abierto/cerrado** | Se agregan reglas y observadores sin editar `MotorAlertas` | `agregarRegla()`, `suscribir()` |
| **L — Sustitución de Liskov** | Cualquier `ObservadorAlertas` puede reemplazar a otro; `ObservadorBitacora` se suscribe como `bitacora::add` sin que el motor lo note | `Main.java` línea 34 |
| **I — Segregación de interfaces** | `Trazable` aporta solo trazabilidad; `ReglaAlerta` y `ObservadorAlertas` son interfaces de un solo método | `Trazable`, `ReglaAlerta`, `ObservadorAlertas` |
| **D — Inversión de depender** | `Reglas` depende de la interfaz `ReglaAlerta`, no de las implementaciones concretas; el motor solo conoce `ReglaAlerta` y `ObservadorAlertas` | `List<ReglaAlerta>`, `List<ObservadorAlertas>` |

## 3. Las tres alertas y justificación de los umbrales

| Tipo de alerta | Magnitud | Umbral por defecto | Justificación del umbral |
|---|---|---|---|
| `FOCO_SEVERO` | `SEVERIDAD_FOCO` | **2.0** | La severidad de una lesión foliar se califica en escala 0–5. El valor 2.0 marca el paso de *leve* a *moderado*: por debajo el foco se controla con manejo cultural, a partir de 2.0 ya justifica aplicación fitosanitaria. |
| `INCIDENCIA_ALTA` | `INCIDENCIA_PARCELA` | **15.0 %** | Es el porcentaje de plantas afectadas de la parcela. En el 15 % de incidencia el costo del control químico deja de ser rentable si se espera más, por eso se dispara la alerta en ese punto. |
| `REINCIDENCIA` | `FOCOS_TRAS_TRATAMIENTO` | **0.0** | Cualquier foco que reaparezca *después* de aplicar el tratamiento indica que el producto no funcionó o hubo reinfestación. El umbral es 0: basta **un** foco para alertar. |

**Comparación estricta (`>`), no `>=`:** una lectura con el valor **exactamente** igual al
umbral **no** dispara la alerta (caso límite cubierto por las pruebas). De ese modo el
umbral representa un máximo permitido, no un valor ya excedido.

**Por qué el umbral no vive en la regla:** si `severidadMaxima` estuviera escrito dentro
de `Reglas.focoSevero()`, cambiarlo obligaría a editar la regla, recompilar y volver a
probar todo. Al vivir en `Configuracion.INSTANCIA` (Singleton), `Main` lo cambia en
tiempo de ejecución y las tres reglas lo leen en la siguiente evaluación — sin modificar
ninguna clase.

## 4. Patrones aplicados

- **Factory** — `FabricaProductos.crear(TipoProducto, nombre, cantidad)` concentra la
  creación de los tres productos y genera el código de trazabilidad. El `switch` sobre
  `TipoProducto` es **exhaustivo y sin `default`**: si se agrega un cuarto tipo de
  producto, el compilador obliga a implementarlo.
- **Observer** — `MotorAlertas` mantiene `List<ObservadorAlertas>` y llama
  `notificar(alerta)` a cada uno. `Main` suscribe la consola y la bitácora sin que el
  motor conozca ninguna de las dos.
- **Strategy** (reutilizado del Taller 3) — cada `ReglaAlerta` es una estrategia
  distinta evaluada por el mismo motor.
- **Singleton** — el enum `Configuracion` con constante `INSTANCIA` centraliza los
  tres umbrales en un único punto de cambio.

## 5. Pruebas

| Archivo | Pruebas | Qué cubre |
|---|---|---|
| `FabricaProductosTest` | 4 | Crea los tres tipos, genera códigos únicos y valida los campos |
| `ReglasTest` | 7 | Disparo de cada alerta + caso límite: el valor igual al umbral **no** dispara |
| `MotorAlertasTest` | 4 | Publica a todos los observadores, ignora lecturas sin regla aplicable y devuelve el recuento |

```
Tests run: 15, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

### Ejecutar

```bash
mvn clean verify     # compila y corre las 15 pruebas
```

En IntelliJ: panel **Maven → Lifecycle → doble clic en `test`**.
Para ver el motor en acción: ejecutar `Main.java` (clic derecho → Run).

## 6. Pull request

- **Rama:** `taller04-solid-alertas` → `main`
- **PR:** https://github.com/maelbusan-cell/G03_FitoScan/pull/1

## 7. Declaración de uso de herramientas de IA

<!-- AQUÍ: ajusta el texto a lo que realmente hiciste tú antes de subirlo. -->
Este taller se utilizó asistencia
de herramientas de inteligencia artificial para la exploración de ideas de diseño y la
revisión de fragmentos de código asi como la redaccion de este documento. 
## Taller 4: SOLID, Factory y Observer

FitoScan es el proyecto integrador del grupo G03. Gestiona productos del ámbito fitosanitario, como cultivos, focos de plagas e insumos, y genera alertas para situaciones que requieren atención.

La creación de productos se centraliza en `FabricaProductos`. El sistema de alertas separa cada regla de evaluación y permite que `MotorAlertas` notifique los resultados a varios observadores. Así, las alertas pueden mostrarse en consola y guardarse en una bitácora en memoria.

El motor contempla tres alertas del dominio:

- `FOCO_SEVERO`: detecta focos cuya severidad supera el umbral configurado.
- `INCIDENCIA_ALTA`: informa incidencias superiores al límite establecido.
- `REINCIDENCIA`: identifica focos que reaparecen después de un tratamiento.

Esta organización separa el dominio, las reglas, la fábrica y las alertas en paquetes distintos, lo que facilita mantener y ampliar el proyecto.
