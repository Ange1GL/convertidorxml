# convertidorxml

Convierte XML en un `String` de Java, y un `String` de Java en XML legible.

> También incluye [json-a-records](json-a-records/README.md): convierte un spec OpenAPI 3.0 (JSON) en records de Java 21 con Javadoc.

> También incluye [javadoc-plantilla](javadoc-plantilla/README.md): agrega el esqueleto de Javadoc (`@param`, `@return`, `@throws`) a un archivo Java completo.

> También incluye [xml-a-jaxb](xml-a-jaxb/README.md): convierte un XML en clases Java con anotaciones `jakarta.xml.bind`.

## Uso

1. Abre `index.html` en tu navegador (no necesita instalación ni servidor).
2. Pega tu XML o tu String.
3. Pulsa **XML → String** o **String → XML**.
4. Pulsa **Copiar**.

## XML → String

Con **String en una sola línea** marcado se quitan los saltos de línea y la indentación. Sin marcar, genera un String partido con `+` que conserva el formato.

Java no admite un string literal de más de 65.535 bytes. Para un XML más grande, léelo desde un archivo.

## String → XML

Puedes pegar la declaración completa (`String xml = "...";`), solo el texto entre comillas o el contenido sin comillas.

Si el String viene en una sola línea, el XML se muestra con sangría. Si ya trae saltos de línea (`\n`), se respeta su formato.
