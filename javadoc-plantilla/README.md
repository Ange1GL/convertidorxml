# Plantillas de Javadoc para Java

Pega un archivo Java completo y la herramienta agrega el esqueleto del Javadoc a cada elemento. Tú solo completas las descripciones.

## Uso

1. Abre `index.html` en tu navegador (no necesita instalación ni servidor).
2. Pega tu archivo Java, o ábrelo con **Abrir archivo** (o pulsa **Cargar ejemplo**).
3. Elige qué documentar y el estilo. El resultado se actualiza solo.
4. Pulsa **Copiar** o **Descargar**.

## Qué agrega

| Elemento | Etiquetas |
|---|---|
| `record` | `@param` por cada componente (y `@param <T>` si es genérico) |
| clase, interfaz, enum | `@param <T>` si es genérica |
| campo, constante de enum | solo el comentario |
| constructor | `@param` por parámetro y `@throws` |
| método | `@param <T>`, `@param` por parámetro, `@return` (si no es `void`), `@throws` por cada excepción declarada |

Con **Descripciones: Vacías** solo se escriben las etiquetas con el nombre (`@param nombre`), para que tú pongas el texto. Con **Genéricas** se agrega una frase de relleno (`Obtiene nombre.`, `Valor de id.`) que luego puedes reemplazar.

## Si ya hay Javadoc

Por defecto se respeta lo que ya escribiste y solo se agregan las etiquetas que faltan, en su lugar y en el orden en que se declaran los parámetros. Ejecutarlo dos veces no duplica nada. También puedes elegir **No tocarlo**. Un Javadoc con `{@inheritDoc}` nunca se modifica.

## Opciones

- Documentar: tipos, campos, constantes de enum, constructores y métodos (cada uno se activa por separado).
- Visibilidad: todos, o solo `public` y `protected`. Los miembros de una interfaz cuentan como `public`.
- Omitir métodos con `@Override` (activado por defecto).

## Límites

- No es un compilador: recorre los tokens del archivo para encontrar declaraciones. Se probó con 150 archivos del JDK (código intacto y resultado estable al repetir), pero un archivo con errores de sintaxis puede dar resultados raros.
- Un campo declarado en grupo (`int a, b;`) recibe un solo comentario.
- Los constructores compactos de un record no se documentan.
- Las clases anónimas y locales dentro de métodos no se documentan.
