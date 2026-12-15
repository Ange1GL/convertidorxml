# XML a clases JAXB

Pega un XML y obtén las clases Java mapeadas con `jakarta.xml.bind` (JAXB 4): `@XmlRootElement`, `@XmlAccessorType`, `@XmlType`, `@XmlElement`, `@XmlAttribute` y `@XmlValue`.

## Uso

1. Abre `index.html` en tu navegador (no necesita instalación ni servidor).
2. Pega el XML (o pulsa **Cargar ejemplo**). Puede venir con texto de un log antes o después; se recorta solo.
3. Ajusta el paquete (por defecto `models.base`) y las opciones. El Java se actualiza solo.
4. Pulsa **Copiar**.

## Qué se genera

| Parte del XML | Java |
|---|---|
| elemento raíz | clase con `@XmlRootElement(name = "...")` |
| cada clase | `@XmlAccessorType(XmlAccessType.FIELD)` y `@XmlType(name = "", propOrder = {...})` |
| elemento con texto | campo con `@XmlElement(name = "...")` |
| elemento con hijos | clase anidada (`public static class`) |
| elemento que se repite | `List<T>` con getter que la crea vacía, como xjc |
| atributo | `@XmlAttribute(name = "...")` |
| elemento con atributos y texto | campo `value` con `@XmlValue` |
| namespace | `namespace = "..."` en las anotaciones |

Los nombres se pasan a Java: `STDL_TRAN_NUMAUT` → campo `stdlTranNumaut` y clase `StdlTranNumaut`. El nombre original queda en `name = "..."`.

Si un elemento aparece varias veces con estructuras distintas (por ejemplo, unos con `NOTA` y otros sin), se unen todos los campos en una sola clase.

## Opciones

- **Paquete** y **nombre de la clase raíz** (si lo dejas vacío, sale del elemento raíz).
- **Tipos:** todo `String` (por defecto, seguro con ceros a la izquierda como `0010`), o inferir `Integer`, `Long`, `BigDecimal` y `Boolean`.
- **Salida:** clases anidadas en la raíz, o un archivo por clase.
- **Javadoc:** cada clase y campo lleva el nombre XML y un ejemplo del valor.
- **Getters y setters.**

## Límites

- Los valores se toman del XML que pegas: un campo que en tu muestra siempre trae números pero en otros casos trae texto saldrá numérico con «Inferir». Con «Todo String» no pasa.
- Si un elemento mezcla texto y elementos hijos, el texto se ignora (se muestra un aviso).
- No genera `@XmlSchema`/`package-info.java`: el namespace va en cada anotación.
- Son clases normales (no `record`), porque JAXB necesita un constructor vacío y campos modificables.
