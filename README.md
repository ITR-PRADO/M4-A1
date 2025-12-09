# Refactorización de Sistema de Gestión de Pedidos con Principios SOLID (Java)

Este repositorio contiene la refactorización de un sistema de gestión de pedidos en Java, aplicando los principios SOLID para mejorar su diseño, mantenibilidad y extensibilidad.

## Explicación de la Refactorización SOLID

A continuación se detallan los principios SOLID aplicados y cómo mejoraron el diseño del sistema de gestión de pedidos.

### 1. Principio de Responsabilidad Única (SRP)
**Problema original:** La clase `OrderManager` original era responsable de procesar la lógica de la orden, calcular impuestos, guardar en la base de datos, enviar notificaciones y generar informes. Tener tantas responsabilidades la hacía difícil de mantener y probar.

**Mi solución:** Dividí estas responsabilidades en clases separadas, cada una con una única función clara:
*   `DefaultTaxCalculator`: Solo calcula impuestos.
*   `EmailNotificationService`: Solo envía notificaciones.
*   `PdfReportGenerator`: Solo genera informes.
*   `MySqlDatabase`: Solo se encarga de guardar datos.
*   `OrderProcessor`: Su única tarea es coordinar a las demás, sin hacer el trabajo de ellas.

### 2. Principio de Abierto/Cerrado (OCP)
**Problema original:** Cuando se quería añadir un nuevo tipo de orden, había que modificar directamente el método `processOrder` de la clase `OrderManager`, lo que introducía riesgos.

**Mi solución:** Creé una interfaz `IOrder`. Ahora, cada tipo de orden (como `StandardOrder` o `ExpressOrder`) implementa esta interfaz.
*   El `OrderProcessor` trabaja con `IOrder`, sin saber los detalles de cada tipo.
*   Si quieres añadir una `InternationalOrder` (como hice de ejemplo), solo creas una nueva clase que implemente `IOrder`, y el sistema la procesa automáticamente sin tocar el `OrderProcessor`. Es decir, el sistema está "abierto a la extensión" (nuevos tipos de orden) pero "cerrado a la modificación" (no hay que cambiar el `OrderProcessor`).

### 3. Principio de Sustitución de Liskov (LSP)
**Problema original:** La clase `ReadOnlyOrderManager` violaba este principio porque, al ser una subclase de `OrderManager`, lanzaba una excepción al intentar guardar (`saveToMySQL`). Esto significaba que no podías reemplazar un `OrderManager` por un `ReadOnlyOrderManager` sin que el programa pudiera fallar inesperadamente.

**Mi solución:** Eliminé esa jerarquía de herencia problemática. En su lugar, utilicé la **composición**:
*   Si necesito un "procesador de solo lectura", simplemente creo una instancia de `OrderProcessor` y **no le paso** un componente de base de datos (le paso `null`).
*   El `OrderProcessor` verifica si tiene un componente de base de datos antes de intentar guardar. Así, logro el comportamiento de "solo lectura" sin excepciones y sin romper el contrato del `OrderProcessor`.

### 4. Principio de Segregación de Interfaces (ISP)
**Problema original:** La interfaz `ISuperOrderProcessor` era demasiado grande. Forzaba a las clases a implementar métodos que no necesitaban, como le pasaba a `ReadOnlyOrderManager` con `saveToMySQL` y `sendEmailConfirmation`.

**Mi solución:** Creé interfaces más pequeñas y específicas para cada tarea: `IDatabase`, `ITaxCalculator`, `INotificationService`, `IReportGenerator`.
*   Ahora, las clases solo implementan las interfaces que realmente necesitan, lo que hace el código más limpio y modular.

### 5. Principio de Inversión de Dependencia (DIP)
**Problema original:** La clase `OrderManager` dependía directamente de `MySQLDatabase`, una clase concreta. Esto creaba un fuerte acoplamiento y hacía difícil cambiar la base de datos o probar el `OrderManager` sin la base de datos real.

**Mi solución:** Introduje la interfaz `IDatabase` como una abstracción.
*   El `OrderProcessor` (que es una clase de "alto nivel") ahora depende de la interfaz `IDatabase` (una abstracción), no de la implementación específica `MySqlDatabase`.
*   La base de datos concreta (`MySqlDatabase`) se crea por separado y se le "inyecta" al `OrderProcessor` a través de su constructor. Esto "invierte" la dependencia: el módulo de alto nivel no depende de los detalles de bajo nivel, sino de abstracciones. Así, es fácil cambiar a otra base de datos o usar un _mock_ para pruebas.

## Cómo ejecutar el proyecto

1.  **Compilar:**
    Navega a la raíz del proyecto en tu terminal. Ejecuta el siguiente comando para compilar los archivos Java:
    ```bash
    javac -d out src/com/solid/refactored/**/*.java
    ```
    Si el comando anterior falla en tu entorno (ej. por expansión de glob), puedes compilar manualmente cada archivo o ajustar el comando.

2.  **Ejecutar:**
    Una vez compilado, puedes ejecutar la aplicación principal:
    ```bash
    java -cp out com.solid.refactored.OrderSystemRefactored
    ```

Esto demostrará el funcionamiento del sistema refactorizado y cómo se aplican los principios SOLID.
