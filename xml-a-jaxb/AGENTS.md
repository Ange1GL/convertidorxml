# AGENTS.md — xml-a-jaxb

Herramienta que convierte un XML en clases Java anotadas con `jakarta.xml.bind` (JAXB 4, paquete `jakarta.*`, no `javax.*`).

## Reglas

- Es **un solo archivo** (`index.html`) con JavaScript sin dependencias, sin build y sin servidor. El XML se lee con `DOMParser` del navegador.
- Siempre se generan `@XmlRootElement` (solo en la raíz), `@XmlAccessorType(XmlAccessType.FIELD)` y `@XmlType(name = "", propOrder = ...)`. El `propOrder` solo lista campos de elemento y se omite si la clase tiene `@XmlValue`.
- El nombre XML siempre va explícito en `name = "..."`.
- Las clases deben **funcionar de verdad con JAXB**: el resultado se prueba con un viaje de ida y vuelta (unmarshal y marshal).
- Todo texto que sale del XML se escapa antes de ir a Javadoc (`escDoc`) o a un literal Java (`escJava`).
- Interfaz simple, textos en español.

## Estructura del código

1. Nombres: `aPascal`, `aCamel` (las partes en MAYÚSCULAS se pasan a minúsculas), palabras reservadas.
2. Lectura: `extraerXml` recorta el texto de log alrededor del XML; `leerXml` usa `DOMParser`.
3. Estructura: `fusionar` une todas las apariciones de un elemento en un solo nodo; un hijo es lista si en algún padre aparece más de una vez.
4. Modelo: `construirClase` crea las clases y campos (atributos, `@XmlValue`, elementos).
5. Generación: `renderClase`, `renderAccesores`, `importsDe` (calculado sobre el código sin comentarios ni textos), `generar`.

## Cómo probar

- En el navegador: **Cargar ejemplo** y cambia las opciones. El ejemplo cubre log alrededor, atributos, `@XmlValue`, hijos anidados, listas de objetos y de texto, y un elemento solo con espacios.
- Ida y vuelta: copia la salida (por ejemplo sin Javadoc ni accesores) a un proyecto con `jakarta.xml.bind-api` y `jaxb-runtime` 4.x, haz `unmarshal` del XML original y `marshal` de vuelta; el XML debe quedar igual.
