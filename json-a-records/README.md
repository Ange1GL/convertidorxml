# OpenAPI 3.0 a records de Java 21

Pega un spec **OpenAPI 3.0 en JSON** (el mismo formato de Swagger Editor) y obtén los records de Java 21 de sus esquemas, con Javadoc incluido. También puede generar clases (POJO).

## Uso

1. En Swagger Editor, exporta con **File → Convert and save as JSON** (el editor trabaja en YAML; esta herramienta lee JSON).
2. Abre `index.html` en tu navegador (no necesita instalación ni servidor).
3. Pega el JSON (o pulsa **Cargar ejemplo**).
4. Elige el esquema (o `(todos)`), el paquete, el tipo y la salida. El Java se actualiza solo.
5. Pulsa **Copiar**.

Si pegas un JSON que no es un spec (un ejemplo de request/response), también lo convierte infiriendo los tipos; el nombre de la clase raíz se toma del campo «Nombre raíz».

## Qué se genera

- Un tipo por cada esquema de `components.schemas`.
- Un tipo por cada request/response con esquema **en línea** en `paths` (se puede desactivar). Se llaman `<operationId>Request` y `<operationId>Response`; si una operación tiene varias respuestas con esquema, `<operationId>Response200`, etc. Sin `operationId` se usa el método y la ruta.
- Cada objeto en línea dentro de un esquema genera su propio tipo.

## Javadoc

Sale de la spec: el `description` del esquema va en el tipo y el `description` de cada propiedad va en su `@param`. Además se agrega `Obligatorio.` si está en `required` y `Ejemplo: ...` si hay `example` escalar. Si no hay `description`, queda un texto genérico (`Valor del campo "x".`).

## Tipos

| OpenAPI | Java |
|---|---|
| `string` | `String` |
| `string` + `date` / `date-time` / `uuid` / `binary` | `LocalDate` / `OffsetDateTime` / `UUID` / `byte[]` |
| `string` con `enum` | un `enum` (con `@JsonProperty` si el valor no coincide con el nombre de la constante) |
| `integer` / `integer` + `int64` | `Integer` / `Long` |
| `number` / `number` + `float` / `double` | `BigDecimal` / `Float` / `Double` |
| `boolean` | `Boolean` |
| `array` / `array` + `uniqueItems` | `List<T>` / `Set<T>` |
| `object` con `properties` | un record nuevo |
| `object` con `additionalProperties` | `Map<String, T>` |
| `$ref` | el tipo del esquema referenciado |
| `allOf` | un solo tipo con las propiedades de todas las partes (no hay herencia) |
| `oneOf` / `anyOf` o tipo no inferible | `Object` (se muestra un aviso) |

Se usan tipos envoltorio (`Integer`, no `int`) porque un campo puede venir ausente o `null`; por eso `nullable` no cambia el tipo.

## Opciones de salida

| Opción | Efecto |
|---|---|
| Record / Clase | `public record Pet(...) {}` o POJO con getters, setters, `equals`, `hashCode`, `toString` |
| Un solo bloque | Todos los tipos juntos; solo el primero es `public` |
| Objetos en línea anidados | Los objetos y enums en línea van dentro de su tipo padre (`Pet.Status`); los esquemas con nombre quedan arriba |
| Un archivo por tipo | Cada tipo con su `package` e imports, separados por `// ===== X.java =====` |
| `@JsonProperty` | Se agrega cuando el nombre Java difiere del nombre del JSON (`birth_date` → `birthDate`) |

## Límites

- Solo JSON y solo OpenAPI 3.x (un spec Swagger 2.0 se rechaza con un mensaje). Solo `$ref` internos (`#/...`).
- `oneOf` / `anyOf` no se convierten.
- Enums numéricos se tratan como su tipo base.
- En un JSON simple, `1.0` se lee como entero porque `JSON.parse` no distingue `1` de `1.0`.
