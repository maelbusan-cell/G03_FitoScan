## Taller 4: SOLID, Factory y Observer

FitoScan es el proyecto integrador del grupo G03. Gestiona productos del ámbito fitosanitario, como cultivos, focos de plagas e insumos, y genera alertas para situaciones que requieren atención.

La creación de productos se centraliza en `FabricaProductos`. El sistema de alertas separa cada regla de evaluación y permite que `MotorAlertas` notifique los resultados a varios observadores. Así, las alertas pueden mostrarse en consola y guardarse en una bitácora en memoria.

El motor contempla tres alertas del dominio:

- `FOCO_SEVERO`: detecta focos cuya severidad supera el umbral configurado.
- `INCIDENCIA_ALTA`: informa incidencias superiores al límite establecido.
- `REINCIDENCIA`: identifica focos que reaparecen después de un tratamiento.

Esta organización separa el dominio, las reglas, la fábrica y las alertas en paquetes distintos, lo que facilita mantener y ampliar el proyecto.
