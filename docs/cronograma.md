# Cronograma Inicial — Caso de Estudio Distribuidora (Plan de Proyecto)

**Proyecto:** App de compras con cálculo automático de despacho
**Fecha de inicio:** xx-09-2025 (TZ América/Santiago)
**Alcance base:** RF/RNF y HU definidos en `README.md` e `historias_de_usuario.md`

---

## 1) Enfoque y supuestos de planificación

* **MVP**: catálogo + carrito + dirección/distancia + cálculo de despacho (RB-01..RB-04) + confirmación de pedido + autenticación Google (mínimo).
* **Iteraciones cortas** (daily commits), con **Project Board** en GitHub: *Backlog · En curso · QA · Hecho*.
* **Criterio de priorización**: primero HU Must (HU-01..HU-09, HU-12), luego Should/Could (HU-10..HU-13).

---

## 2) Hitos

* **M1 (02-sep)**: Requisitos/Historia validados + diseño de datos.

* **M2 (04-sep)**: Módulo de **cálculo de despacho** completo con pruebas unitarias (HU-05..HU-07, RNF-PERF).

* **M3 (07-sep)**: **Catálogo/Carrito** funcional (HU-02, HU-03) + validaciones (HU-12).

* **M4 (09-sep)**: **Dirección/Distancia/Cobertura** + Resumen (HU-04, HU-08).

* **M5 (11-sep)**: **Checkout/Confirmación** + persistencia (HU-09).

* **M6 (12-sep)**: **Autenticación Google** mínimo viable (HU-01) + flujo invitado (HU-13).

* **M7 (14-sep Finalizacion Módulo T. de App's Móviles)**: QA final (casos por HU), política de privacidad base, documentación y cierre.

---

## 3) Calendario detallado (Gantt ligero)

> Fechas 2025, formato dd-mmm. Las tareas marcan dependencia con →

| Fecha      | Tarea                                                        | Entregable                                                | Depende de          |
| ---------- | ------------------------------------------------------------ | --------------------------------------------------------- | ------------------- |
| **01-sep** | Crear repo, tablero Projects y Issues (plantillas)           | Repo con Project (*Backlog/En curso/QA/Hecho*), etiquetas | —                   |
| **01-sep** | Consolidar RF/RNF + HU (Must)                                | `README.md` y `historias_de_usuario.md` actualizados      | —                   |
| **02-sep** | Modelo de datos (Producto, Pedido, Ítem, Cliente)            | `docs/modelo_datos.md` (UML simple)                       | RF/RNF              |
| **02-sep** | Diseño de API interna/métodos (cálculo, validación)          | `docs/arquitectura.md`                                    | RF/RNF              |
| **03-sep** | Implementar **cálculo de despacho** (RB-01..RB-04)           | `src/calc/DespachoService.*` + tests                      | Modelo/API          |
| **03-sep** | Pruebas unitarias bordes (49.999 vs 50.000, 20.0 vs 20.1 km) | `tests/DespachoServiceTest.*`                             | Cálculo             |
| **04-sep** | Medición simple de performance (RNF-PERF)                    | Informe corto en `docs/`                                  | Cálculo             |
| **04-sep** | Catálogo mínimo + carga de datos de ejemplo                  | `src/catalog/*`                                           | Modelo              |
| **05-sep** | **Carrito** (agregar/quitar/actualizar)                      | `src/cart/*`                                              | Catálogo            |
| **05-sep** | Validaciones de entrada (HU-12)                              | Manejo de errores/mensajes                                | Carrito             |
| **06-sep** | Pantalla/flujo de **dirección y distancia**                  | `src/shipping/*`                                          | Carrito             |
| **07-sep** | Composición **Resumen (Subtotal/Despacho/Total)**            | `src/checkout/Resumen*`                                   | Distancia + Cálculo |
| **08-sep** | **Confirmación de pedido** + persistencia                    | `src/checkout/Confirmacion*` + `data/`                    | Resumen             |
| **09-sep** | Autenticación **Google** (mínimo viable) + Invitado          | `auth/*`                                                  | Confirmación        |
| **10-sep** | **Historias Should**: Historial (HU-10)                      | `src/orders/Historial*`                                   | Confirmación        |
| **11-sep** | **Admin básico**: parámetros (tarifas/radio) (HU-11)         | `src/admin/*`                                             | Cálculo             |
| **12-sep** | QA funcional por HU (G/W/T) + matriz de pruebas              | `docs/qa_matriz_hu.md`                                    | Todas               |
| **13-sep** | Revisión RNF (UX mensajes, logs, privacidad)                 | Ajustes de UX + `docs/politica_privacidad.md`             | QA                  |
| **14-sep** | Documentación final y demo                                   | `README` final + `docs/release_notes.md`                  | QA                  |

---

## 4) Desglose por épicas

### EP-1 Autenticación

* HU-01 (Google Sign-In, mínimo)
* HU-13 (Invitado sin checkout)

### EP-2 Catálogo/Carrito

* HU-02 (Catálogo)
* HU-03 (Carrito)

### EP-3 Dirección/Distancia/Cobertura

* HU-04 (Dirección + distancia; validación cobertura ≤ 20 km)
* HU-12 (Validaciones)

### EP-4 Cálculo y totales

* HU-05 (Gratis ≥ 50.000)
* HU-06 (\$150/km 25k–49.999)
* HU-07 (\$300/km < 25k)
* HU-08 (Resumen Subtotal/Despacho/Total)

### EP-5 Checkout

* HU-09 (Confirmar pedido, persistencia)
* HU-10 (Historial — Should)

### EP-6 Administración

* HU-11 (Parámetros de despacho — Should)

---

## 5) Carga de trabajo y responsables

> Ajustar según equipo. Si trabajas solo, usa *Dailies* de 60–90 min y *Weekly Review*.

* **Producto/PM**: priorización de HU y aceptación de M1–M7.
* **Dev**: implementación por épicas, ownership del módulo de cálculo y checkout.
* **QA**: definición de casos por HU, ejecución y reporte (matriz G/W/T).

---

## 6) Riesgos y mitigaciones

* **R1 Cambios de tarifa/radio**: parametrizar valores (HU-11); *feature flags*.
* **R2 Ambigüedad en gratis ≥ 50k**: acordado en RB-01; dejar tests que lo fijen.
* **R3 Integración Google**: si falla, permitir flujo invitado (HU-13) y reintento.
* **R4 Distancia errónea**: validaciones y ayudas de entrada (HU-12).

---

## 7) Definition of Done (DoD)

* **Código** con pruebas de unidad mínimas (cálculo RB) y manejo de errores.
* **Criterios de aceptación** de la HU en verde (G/W/T).
* **Documentación** actualizada (README, historias, notas de versión).
* **Demostración** del flujo completo: catálogo→carrito→distancia→cálculo→resumen→confirmación.

---

## 8) Configuración del Project en GitHub (sugerida)

**Columnas**: Backlog · En curso · QA · Hecho
**Etiquetas**: `hu-01`..`hu-13`, `bug`, `enhancement`, `docs`, `qa`
**Plantillas de Issue** (ejemplo HU):

```
[Tarea] HU-05 Cálculo despacho (gratis ≥ 50.000)
Descripción: Implementar reglas RB-01, casos borde 49.999/50.000, 20.0/20.1 km.
Criterios de aceptación: ver historias_de_usuario.md
Pruebas: unitarias + manuales (matriz QA)
```

---

## 9) Métricas de seguimiento

* **Burn-up** por HU Must completadas.
* **Errores abiertos/cerrados** por semana.
* **Tiempo de ciclo** por épica.

---

## 10) Cierre

Este cronograma prioriza **HU Must** y fija un camino crítico: **cálculo → carrito → distancia/resumen → checkout**. Con los hitos M1..M7 se asegura una entrega incremental y demostrable del caso de estudio.
