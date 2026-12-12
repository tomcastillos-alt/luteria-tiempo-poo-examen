# Lutería Tiempo - Sistema de Gestión de Restauración

Aplicación de escritorio desarrollada en **Java** y **JavaFX** con persistencia en **MySQL** para la gestión integral de un taller especializado en la restauración de instrumentos musicales antiguos (cuerda antigua, viento madera y percusión antigua).
> Devs:
> Tomás Castillo -
> Stevens Limage
> 
## Descripción del Proyecto

**Lutería Tiempo** administra el ciclo completo de restauración de piezas históricas entregadas por clientes custodios: desde el ingreso y diagnóstico inicial, pasando por el trabajo artesanal y afinación, hasta la devolución final. El sistema automatiza el cálculo del costo estimado de restauración según la especialidad del instrumento, su antigüedad y su grado de deterioro.

> Este proyecto corresponde al examen de la asignatura Programación Orientada a Objetos.


## Características Principales

* **Gestión de Clientes Custodios:** Registro, validación (RUT chileno, teléfono, correo, dirección) y asociación 1:N con instrumentos.
* **Registro Especializado de Instrumentos:**
    * Generación automática e inmodificable de código único con formato `LDT-AA-NNNN` (ej. `LDT-26-0014`).
    * Habilitación dinámica de campos en la interfaz según el tipo de instrumento seleccionado (bloqueando los atributos que no corresponden).
* **Cálculo Polimórfico de Costos (`Restaurable`):** Cálculo automático del presupuesto estimado en pesos chilenos (`CLP`) y generación de ficha de resumen técnico.
* **Control de Flujo de Estados:** Transición secuencial estricta:
  `Ingresado a diagnóstico` $\rightarrow$ `En restauración artesanal` $\rightarrow$ `En afinación y pruebas` $\rightarrow$ `Devuelto al custodio`.
* **Filtros y Visualización:** Tabla interactiva con filtrado por tipo y estado, además de diferenciación visual por estado en las filas.
* **Persistencia en MySQL:** Arquitectura desacoplada mediante patrón **DAO** (*Data Access Object*) con lectura externa de credenciales (`db.properties`).

## Arquitectura y modelo POO

El sistema aplica todo lo aprendido durante el semestre:

* **Clase Abstracta `Instrumento`:** Define los atributos comunes (`codigo`, `nombre`, `marca`, `anioFabricacion`, `gradoDeterioro`, `fechaIngreso`, `estado`, `rutCliente`) y calcula la antigüedad ($A = 2026 - \text{año}$).
* **Clases Hijas:**
    * `CuerdaAntigua`: Tipo de encordado (`Tripa`, `Nylon`, `Acero`) y número de cuerdas ($4$ a $12$).
    * `VientoMadera`: Sistema de llaves (`Boehm`, `Alemán`, `Simple`) y número de llaves ($0$ a $25$).
    * `PercusionAntigua`: Tipo de parche (`Cuero natural`, `Piel sintética`, `Membrana mixta`) y diámetro en cm ($20$ a $80$).
* **Interfaz `Restaurable`:** Implementada por las tres especialidades para estandarizar:
    * `calcularCostoRestauracion(): int`
    * `obtenerResumenTecnico(): String`



## Retroalimentación del profesor (07/12/2026)

Reglas de negocio adicionales:

- [ ] **R1. Avance de estado:** el estado de un elemento solo puede cambiar al siguiente en el orden definido. Un elemento en el último estado no puede editarse ni eliminarse.

Requisitos de interfaz adicionales:

- [ ] **I3. Filtro por tipo:** la vista principal ofrece un selector con la opción `Todos` y cada uno de los tipos, que se combina con la búsqueda de RF3: la tabla muestra solo los elementos que cumplen ambos criterios.

> R1 complementa C6 (orden de estados). I3 se implementa en la vista principal junto con la búsqueda.
