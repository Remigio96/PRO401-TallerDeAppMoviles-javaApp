# Requisitos del Proyecto (Caso de Estudio)

**Proyecto:** Aplicación de compras con cálculo automático de despacho a domicilio
**Versión:** 1.x
**Fecha:** x

---

## Caso de estudio
Una empresa de distribución de alimentos, ha incluido dentro de su servicio a sus clientes, el servicio de despacho a domicilio, por compras sobre 50 mil pesos, dentro de un radio de 20 km. Para compras entre 25000 a 49999, entonces se cobrará una tarifa de $150 pesos por kilómetro recorrido.

Y si el total de compra es menor, se cobrará $300 pesos por kilómetro recorrido. El dueño de la distribuidora, ha encargado el desarrollo de una aplicación, en donde un usuario pueda realizar compra de productos de la distribuidora, y realice el cálculo automáticamente por despacho, dependiendo de las reglas de negocio. Los usuarios pueden registrarse a la aplicación, por medio de cuentas Gmail.

## 1. Contexto y objetivo

La empresa de distribución de alimentos incorpora **despacho a domicilio** con reglas de precio según el **monto de compra** y **distancia**. El objetivo del sistema es permitir que un **cliente** compre productos, se **autentique con cuenta Gmail**, y obtenga el **cálculo automático del costo de despacho** conforme a las reglas de negocio establecidas.

---

## 2. Alcance (MVP)

* Catálogo, carrito y confirmación de pedido.
* Inicio de sesión con **Google (Gmail)**.
* Captura de **dirección/ubicación** y **distancia (km)** a la sucursal.
* Cálculo del **costo de despacho** aplicando reglas del caso.
* Emisión de **resumen** (subtotal, costo despacho, total) y número de pedido.

> Fuera de alcance por ahora: pagos electrónicos, seguimiento en tiempo real de reparto, múltiples bodegas, integración con mapas/ruteo.

---

## 3. Actores

* **Cliente:** realiza compras y solicita despacho.
* **Administrador:** gestiona catálogo, tarifas y cobertura.
* **Proveedor de identidad Google:** autentica usuarios con cuenta Gmail.

---

## 4. Supuestos y restricciones

* **S-01 Cobertura:** solo dentro de **20 km** desde la sucursal definida.
* **S-02 Moneda:** todos los montos en **CLP**.
* **S-03 Distancia:** MVP permite **ingreso manual** de distancia (integración con mapas queda para una fase posterior).
* **S-04 Redondeo:** resultados en **pesos enteros**; distancia puede admitir un decimal.
* **S-05 Productos alimenticios:** catálogo con precio unitario y stock simple.

---

## 5. Reglas de negocio

* **RB-01 (Gratis):** Si **monto ≥ 50.000** y **distancia ≤ 20 km**, **costo\_despacho = \$0**.

* **RB-02:** Si **25.000 ≤ monto ≤ 49.999** y **distancia ≤ 20 km**, **costo\_despacho = \$150 × km**.

* **RB-03:** Si **monto < 25.000** y **distancia ≤ 20 km**, **costo\_despacho = \$300 × km**.

* **RB-04 (No cobertura):** Si **distancia > 20 km**, no se ofrece despacho.

* **RB-05 (Presentación):** mostrar **Subtotal**, **Costo de despacho** y **Total** por separado.

---

## 6. Requerimientos funcionales (RF)

### 6.1 Autenticación y perfil

* **RF-001**: El sistema **permitirá iniciar sesión con Google** (cuenta Gmail).
* **RF-002**: Al autenticarse, el sistema **creará/actualizará** el perfil del cliente (nombre, email, dirección/es).
* **RF-003**: El sistema **permitirá cerrar sesión**.

### 6.2 Catálogo y carrito

* **RF-010**: Visualizar **catálogo** con nombre, precio y disponibilidad.
* **RF-011**: **Agregar** productos al **carrito**, editar cantidad y **eliminar** ítems.
* **RF-012**: Calcular **subtotal** del carrito en tiempo real.

### 6.3 Dirección, distancia y cobertura

* **RF-020**: Capturar **dirección** de entrega del cliente.
* **RF-021**: Permitir **ingresar distancia (km)** desde la sucursal o validarla si viene estimada.
* **RF-022**: **Validar cobertura**: si **distancia > 20 km**, informar que **no hay despacho** y bloquear la confirmación.

### 6.4 Cálculo de despacho y totales

* **RF-030**: Calcular el **monto de compra** (subtotal) y **aplicar reglas RB‑01..RB‑03** para obtener **costo\_despacho**.
* **RF-031**: **Redondear** resultados a **pesos enteros** (según S‑04).
* **RF-032**: Mostrar **Subtotal**, **Costo de despacho** y **Total**.

### 6.5 Checkout y pedido

* **RF-040**: Confirmar **pedido** (cliente autenticado, dirección válida, cobertura válida).
* **RF-041**: Generar **número de pedido** y persistir datos del pedido (cliente, ítems, distancia, costos, fecha, estado inicial).
* **RF-042**: Presentar **comprobante/resumen** de pedido al cliente.

### 6.6 Administración (básico)

* **RF-050**: Administrador puede **gestionar catálogo** (crear/editar/eliminar productos).
* **RF-051**: Administrador puede **ajustar tarifas** por km y **radio de cobertura** (dentro de límites del caso).

---

## 7. Criterios de aceptación

* **CA‑01 (Gratis)**: *Dado* monto **55.000** y **10 km**, *cuando* calculo despacho, *entonces* **costo = \$0** y **Total = Subtotal**.
* **CA‑02 (Intermedio)**: *Dado* monto **40.000** y **12.0 km**, *cuando* calculo, *entonces* **costo = 150 × 12.0 = \$1.800**; se muestra Subtotal/Despacho/Total.
* **CA‑03 (Bajo)**: *Dado* monto **20.000** y **5.5 km**, *cuando* calculo, *entonces* **costo = 300 × 5.5 = \$1.650** (redondeo estándar).
* **CA‑04 (No cobertura)**: *Dado* **22 km**, *cuando* confirmo, *entonces* el sistema **informa no cobertura** y **no permite** continuar.
* **CA‑05 (Validación)**: *Dado* distancia negativa o texto no numérico, *cuando* ingreso, *entonces* se **rechaza** con mensaje claro.

---

## 8. Requerimientos no funcionales (RNF)

### 8.1 Seguridad y privacidad

* **RNF‑SEC‑01**: Autenticación **OAuth 2.0 con Google**; no almacenar contraseñas.
* **RNF‑SEC‑02**: Protección de datos personales (email, dirección) y políticas de privacidad visibles.
* **RNF‑SEC‑03**: Sesiones con tiempo de expiración razonable y cierre voluntario.

### 8.2 Rendimiento

* **RNF‑PERF‑01**: Cálculo de despacho **< 100 ms** para entradas locales.
* **RNF‑PERF‑02**: Respuesta de pantalla principal **< 2 s** en condiciones normales.

### 8.3 Usabilidad y accesibilidad

* **RNF‑UX‑01**: **Mensajes claros en español (CL)** para validaciones y estados.
* **RNF‑UX‑02**: Formularios con **máscaras/ayudas** para números y kilómetros.
* **RNF‑UX‑03**: Diseño **responsive** para móvil/escritorio (si aplica interfaz web).

### 8.4 Confiabilidad y disponibilidad

* **RNF‑REL‑01**: Persistencia transaccional de pedidos; no perder un pedido confirmado.
* **RNF‑REL‑02**: Disponibilidad objetivo **≥ 99%** mensual (si se despliega en la nube).

### 8.5 Mantenibilidad y observabilidad

* **RNF‑MANT‑01**: Código modular (cálculo de despacho separado del UI).
* **RNF‑MANT‑02**: **Logs** para eventos clave (pedido creado, error de cálculo, validaciones).
* **RNF‑MANT‑03**: **Pruebas unitarias** del módulo de cálculo con coberturas de bordes.

### 8.6 Portabilidad

* **RNF‑PORT‑01**: Arquitectura agnóstica a plataforma; el cálculo de reglas no depende de UI específica (web/móvil).

### 8.7 Cumplimiento legal

* **RNF‑LEG‑01**: Política de privacidad y tratamiento de datos conforme normativa local.

---

## 9. Datos principales

* **Producto {id, nombre, precio, unidad, stock}**
* **Cliente {id, nombre, email, dirección/es}**
* **Pedido {id, clienteId, ítems\[], subtotal, distanciaKm, costoDespacho, total, fecha, estado}**
* **ÍtemPedido {productoId, cantidad, precioUnitario}**

---

## 10. Trazabilidad reglas → requisitos

| Regla | Impacta               | Descripción                               |
| ----- | --------------------- | ----------------------------------------- |
| RB‑01 | RF‑030, RF‑032, CA‑01 | Gratis si monto ≥ 50k y distancia ≤ 20 km |
| RB‑02 | RF‑030, RF‑032, CA‑02 | \$150 × km si 25k–49.999                  |
| RB‑03 | RF‑030, RF‑032, CA‑03 | \$300 × km si < 25k                       |
| RB‑04 | RF‑022, CA‑04         | No cobertura > 20 km                      |
| RB‑05 | RF‑032                | Mostrar Subtotal/Despacho/Total           |

---

## 11. Riesgos y mitigaciones

* **R‑01**: Distancia ingresada errónea → **Validar** rango (0–20) y formato numérico; ayudar con tooltip/placeholder.
* **R‑02**: Tarifas cambian en el tiempo → parametrizar tarifas y radio en configuración (RF‑051).
* **R‑03**: Fallo de autenticación Google → permitir **reintento** y **uso de invitado** sin compra hasta autenticarse.

---

## 12. Cierre

Este documento lista los **requisitos funcionales y no funcionales** del **caso de estudio** para orientar diseño, implementación y validación del sistema.
