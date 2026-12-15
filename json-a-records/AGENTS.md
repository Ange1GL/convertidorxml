# AGENTS.md — json-a-records

Herramienta que convierte un spec **OpenAPI 3.0 en JSON** (formato de Swagger Editor) en código Java 21. Como respaldo acepta un JSON simple de ejemplo.

## Reglas

- Es **un solo archivo** (`index.html`) con JavaScript sin dependencias, sin build y sin servidor. No agregues librerías (por eso no se lee YAML).
- El destino es **Java 21**. Los **records son la prioridad**; las clases (POJO) son secundarias y deben seguir funcionando. Los `enum` se generan igual en ambos modos.
- Todo lo generado **lleva Javadoc**: descripción del tipo y un `@param` por componente del record (en clases, un comentario por campo, getter y setter). Los `description` del spec se usan como texto del Javadoc.
- Todo texto que sale del spec (descripciones, nombres, ejemplos) se escapa antes de ir a Javadoc (`escHtmlDoc`) o a un literal Java (`escJava`).
- Interfaz simple, sin adornos. Textos en español.

## Estructura del código

Las funciones puras van primero y la interfaz al final (bloque `if (typeof document !== 'undefined')`), para poder probarlas con Node.

1. Nombres: `aPascal`, `aCamel`, `singular`, `nombreConstante`. Las palabras reservadas de Java y los métodos de `Object` se evitan agregando `Valor` (campos) o `Dto` (tipos).
2. Esquemas: `tipoDeSchema` traduce un esquema OpenAPI a un tipo Java; `tipoDeRef` resuelve `$ref` (una vez por esquema, con caché en `ctx.refs`); `aplanar` une `allOf`; `registrarObjeto` y `registrarEnum` crean los tipos.
3. Entradas: `modeloDeOpenApi` (components.schemas y request/response en línea de `paths`) y `modeloDeJsonSimple`, que convierte el JSON a un esquema OpenAPI y usa el mismo camino.
4. Generación: `renderTipo` → `renderRecord` / `renderClase` / `renderEnum`, y `generar` según la salida (bloque, anidado, archivos). Los imports se calculan sobre el código sin comentarios ni textos (`importsDe`).

Un esquema en línea que se repite (p. ej. heredado por `allOf`) reutiliza su tipo (`ctx.inline`); en salida anidada se califica (`Pet.Status`).

## Reglas de tipos

Están en la tabla de [README.md](README.md). Siempre tipos envoltorio. `number` sin formato es `BigDecimal`. `oneOf`/`anyOf` y lo no inferible dan `Object` con un aviso en pantalla.

## Cómo probar

Abre `index.html`, pulsa **Cargar ejemplo** y revisa el Java. Para compilar, guarda la salida en archivos (la opción «Un archivo por tipo» separa con `// ===== X.java =====`) y usa `javac`; hace falta una anotación `JsonProperty` en el classpath (o desactiva la opción). El ejemplo cubre: `$ref`, `allOf`, enum, `date`/`date-time`, `additionalProperties`, objeto en línea, nombre reservado (`class`), y request/response en línea de `paths`.
