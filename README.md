# GestorInventario — Pruebas Unitarias y Documentación (v1.0)

Proyecto desarrollado en Java (Maven) enfocado en la estabilización, verificación mediante pruebas unitarias con **JUnit 5** y documentación técnica con **Javadoc** de la clase `GestorInventario`.

## Cambios realizados en esta versión

### 1. Corrección de defectos en `GestorInventario.java`
* **Validación de rango de descuento (`calcularPrecioFinal`):** Se añadió control para lanzar `IllegalArgumentException` cuando `porcentajeDescuento` es menor a `0%` o mayor a `100%`, evitando alteraciones indebidas en el cobro o precios finales negativos.
* **Condición límite de inventario (`hayStockSuficiente`):** Se corrigió la comparación de `stockActual > cantidadSolicitada` a `stockActual >= cantidadSolicitada` para permitir surtir pedidos que consumen exactamente la totalidad del inventario disponible.
* **Validación de número de lote (`generarCodigoLote`):** Se incorporó validación para lanzar `IllegalArgumentException` cuando `numero` es menor o igual a `0`, garantizando códigos de lote válidos.

### 2. Pruebas unitarias (`GestorInventarioTest.java`)
* Implementación de 8 métodos de prueba con **JUnit 5** siguiendo la estructura **AAA** (*Arrange, Act, Assert*) y los principios **FIRST**.
* Cobertura de casos normales, valores límite (`0%`, `100%`, stock exacto, categorías nulas o en blanco) y manejo de excepciones empleando `assertEquals`, `assertTrue`, `assertFalse`, `assertNull` y `assertThrows`.

### 3. Documentación técnica (Javadoc)
* Documentación de la clase y sus métodos públicos especificando reglas de negocio, parámetros (`@param`), retornos (`@return`) y excepciones (`@throws`), además de las etiquetas `@author` y `@version`.
* Generación de la documentación HTML estática disponible en la carpeta [`docs/`](./docs/index.html).