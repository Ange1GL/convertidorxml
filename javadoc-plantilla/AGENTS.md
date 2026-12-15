# AGENTS.md — javadoc-plantilla

Herramienta que agrega plantillas de Javadoc a un archivo Java completo. No genera descripciones con IA: solo el esqueleto (`@param`, `@return`, `@throws`) para que el usuario escriba el texto.

## Reglas

- Es **un solo archivo** (`index.html`) con JavaScript sin dependencias, sin build y sin servidor. No agregues librerías.
- **Nunca debe alterar el código**: solo agrega o reemplaza comentarios. Es la propiedad principal; cualquier cambio debe conservarla.
- Debe ser **idempotente**: ejecutarlo sobre su propia salida no cambia nada.
- Prioridad: records (un `@param` por componente). Después clases, campos, constructores y métodos.
- Respeta el Javadoc existente: solo agrega lo que falta, nunca borra ni reescribe texto del usuario.
- Interfaz simple, textos en español.

## Estructura del código

Funciones puras primero y la interfaz al final (`if (typeof document !== 'undefined')`), para probarlas con Node.

1. `tokenizar`: tokens (identificadores, textos, puntuación). Los comentarios no son tokens: cuelgan del token siguiente (`cm`).
2. `analizar`: recorre los tokens y devuelve los elementos (tipo, campo, constructor, método, constante) con nombre, parámetros, genéricos, `throws` y su Javadoc previo. Se salta cuerpos e inicializadores. No es un parser completo.
3. `etiquetasDe`, `lineasNuevas`: plantilla de un Javadoc nuevo. `completarJavadoc`: agrega solo las etiquetas faltantes a uno existente.
4. `agregarJavadoc`: calcula las ediciones y las aplica de atrás hacia adelante.

## Cómo probar

- En el navegador: **Cargar ejemplo** y cambia las opciones.
- Con Node: extrae el `<script>` y evalúalo. Dos invariantes sobre muchos archivos Java (por ejemplo, de `src.zip` del JDK): (1) los tokens de código antes y después son iguales, (2) volver a ejecutar sobre la salida da el mismo texto. Prueba también el estilo `vacio` y `generico`.
