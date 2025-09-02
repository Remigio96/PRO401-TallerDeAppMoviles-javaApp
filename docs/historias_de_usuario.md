# Historias de Usuario — Caso de Estudio Distribuidora

**Proyecto:** App de compras con cálculo automático de despacho
**Versión:** 1.x
**Fecha:** x

---

## 1) Supuestos

* **S-01 Cobertura:** Despacho disponible solo si **distancia ≤ 20 km**.

* **S-02 Moneda:** Todos los montos en **CLP**; se muestran como enteros.

* **S-03 Redondeo:** El costo de despacho se redondea al **peso entero** más cercano.

* **S-04 Distancia:** El usuario puede ingresar **kilómetros con un decimal** (p. ej., 5.5 km).

* **S-05 Autenticación:** Inicio de sesión con **Google (cuenta Gmail)**.

* **S-06 Catálogo simple:** Productos con nombre, precio y stock básico.

---

## 2) Épicas

* **EP-1 Autenticación** (Google Sign-In)
* **EP-2 Catálogo/Carrito**
* **EP-3 Dirección/Distancia/Cobertura**
* **EP-4 Cálculo de despacho y totales**
* **EP-5 Checkout y confirmación de pedido**
* **EP-6 Administración (básico)**

---

## 3) Historias de Usuario

> Formato: *Como* \[rol], *quiero* \[objetivo], *para* \[beneficio].
> Criterios en estilo Given/When/Then (G/W/T).
> Prioridad : **M**ust / **S**hould / **C**ould / **W**on’t-now.
---
### HU-01 — Iniciar sesión con Google (Gmail) — **M**

**Como** cliente, **quiero** iniciar sesión con mi **cuenta Gmail**, **para** comprar y asociar mis datos de entrega.
**CA**

* (G) Usuario no autenticado, (W) hace clic en “Continuar con Google” y autoriza, (T) el sistema crea/actualiza su perfil y queda autenticado.

* (G) Usuario cancela autorización, (W) vuelve a la app, (T) se muestra mensaje claro y permanece no autenticado.
---
### HU-02 — Ver catálogo — **M**

**Como** cliente, **quiero** ver el **catálogo** con precios, **para** elegir productos.
**CA**

* (G) Catálogo con productos activos, (W) abro la vista, (T) veo nombre, precio y stock disponible.
---
### HU-03 — Gestionar carrito — **M**

**Como** cliente, **quiero** agregar/quitar productos y ajustar cantidades, **para** construir mi compra.
**CA**

* (G) Producto visible, (W) “Agregar al carrito”, (T) el ítem aparece en el carrito con cantidad inicial 1.

* (G) Ítem en carrito, (W) cambio cantidad, (T) se recalcula **subtotal**.

* (G) Ítem en carrito, (W) “Quitar”, (T) el ítem desaparece y el subtotal se actualiza.
---
### HU-04 — Ingresar dirección y distancia — **M**

**Como** cliente, **quiero** ingresar mi **dirección** y **distancia en km**, **para** conocer la cobertura y el costo de despacho.
**CA**

* (G) Formulario de entrega, (W) ingreso **distancia ≤ 20.0 km**, (T) sistema marca **Cobertura: disponible**.

* (G) Formulario de entrega, (W) ingreso **distancia > 20.0 km**, (T) **no** hay cobertura y no se permite continuar al pago.

* (G) Campo distancia vacío/textual, (W) envío, (T) mensaje de validación solicita valor numérico.
---
### HU-05 — Cálculo de despacho (envío gratuito ≥ \$50.000) — **M**

**Como** cliente, **quiero** que el sistema **calcule el costo de despacho** automáticamente, **para** conocer el total a pagar.
**CA (gratis por tramo alto)**

* (G) **Monto = 55.000** y **distancia = 10.0 km**, (W) calculo, (T) **costo\_despacho = \$0**; Total = Subtotal.

* (G) **Monto = 50.000** y **distancia = 20.0 km**, (W) calculo, (T) **costo\_despacho = \$0**.

* (G) **Monto = 50.000** y **distancia = 20.1 km**, (W) calculo, (T) **no cobertura** (> 20 km).
---
### HU-06 — Cálculo de despacho (tramo intermedio \$150/km) — **M**

**Como** cliente, **quiero** que el sistema aplique **\$150 × km** cuando mi compra esté entre **\$25.000 y \$49.999**, **para** pagar el costo correcto.
**CA**

* (G) **Monto = 40.000**, **distancia = 12.0 km**, (W) calculo, (T) **costo = 150×12.0 = \$1.800**.

* (G) **Monto = 49.999**, **distancia = 5.5 km**, (W) calculo, (T) **costo = 150×5.5 = \$825** (redondeo al peso).
---
### HU-07 — Cálculo de despacho (tramo bajo \$300/km) — **M**

**Como** cliente, **quiero** que el sistema aplique **\$300 × km** cuando mi compra sea **< \$25.000**, **para** conocer el costo correcto.
**CA**

* (G) **Monto = 20.000**, **distancia = 5.5 km**, (W) calculo, (T) **costo = 300×5.5 = \$1.650**.

* (G) **Monto = 24.999**, **distancia = 10.0 km**, (W) calculo, (T) **costo = 300×10.0 = \$3.000**.
---
### HU-08 — Mostrar subtotal, costo de despacho y total — **M**

**Como** cliente, **quiero** ver **Subtotal, Costo de despacho y Total** por separado, **para** entender mi pago.
**CA**

* (G) Carrito con ítems, (W) paso al resumen, (T) se muestran los tres valores de forma clara.
---
### HU-09 — Confirmar pedido — **M**

**Como** cliente autenticado, **quiero** confirmar mi **pedido** con cobertura válida, **para** finalizar la compra.
**CA**

* (G) Usuario autenticado, cobertura disponible y totales calculados, (W) confirmo, (T) se genera **número de pedido**, se **persiste** y se muestra **comprobante**.
---
### HU-010 — Ver historial/resumen — **S**

**Como** cliente, **quiero** ver mi **historial de pedidos**, **para** consultar compras anteriores.
**CA**

* (G) Usuario autenticado con pedidos previos, (W) entro a Historial, (T) veo lista con fecha, total, estado.
---
### HU-011 — Administrar catálogo y parámetros — **S**

**Como** administrador, **quiero** gestionar **catálogo** y **parámetros de despacho** (tarifas por km, radio de cobertura), **para** mantener vigente el servicio.
**CA**

* (G) Módulo de admin, (W) edito **\$150/\$300** o **radio (≤ 20 km)**, (T) el cálculo usa los nuevos valores.
---
### HU-012 — Validaciones de entrada — **M**

**Como** cliente, **quiero** que el sistema **valide** montos y kilómetros, **para** evitar errores.
**CA**

* (G) Ingreso texto en distancia, (W) calculo, (T) aparece mensaje “Ingrese un número válido (km)”.

* (G) Ingreso distancia negativa, (W) calculo, (T) aparece mensaje “Distancia debe ser ≥ 0 y ≤ 20 km”.
---
### HU-013 — Navegar como invitado (sin checkout) — **C**

**Como** visitante, **quiero** ver el catálogo y armar carrito, **para** explorar antes de ingresar, **pero** sin poder confirmar el pedido.
**CA**

* (G) Usuario no autenticado, (W) intenta confirmar, (T) se solicita iniciar sesión con Google.

---

