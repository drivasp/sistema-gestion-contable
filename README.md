# Sistema de gestión contable

Aplicación de escritorio en Java con cinco módulos: facturación, descuentos, nómina, inventario y utilidades. El código se recuperó de `SistemaGestionContable.jar` con JD-GUI y se corrigieron cinco errores de cálculo.

| Clase | Error | Corrección |
|---|---|---|
| `Facturacion` | El IVA se calculaba sobre el subtotal | 15 % de la base imponible |
| `Descuentos` | El descuento se sumaba al precio | Se resta |
| `Nomina` | El aporte personal se sumaba al sueldo | Se resta |
| `Inventario` | Las unidades vendidas se sumaban al stock | Se restan |
| `Utilidades` | Los gastos se sumaban a los ingresos | Se restan |

## Abrir en Apache NetBeans

1. File > Open Project y elegir la carpeta del repositorio.
2. Clic derecho en el proyecto > Clean and Build.
3. Clic derecho en el proyecto > Run.

Es un proyecto Maven sin librerías externas. La primera compilación necesita internet para descargar los plugins de Maven.

## Ejecutar el .jar

```
java -jar jar_corregido/SistemaGestionContable.jar
```

## Carpetas

- `src`: código fuente corregido
- `jar_corregido`: `.jar` corregido
- `original`: `.jar` original y código recuperado con JD-GUI
- `pruebas`: programa que compara los dos `.jar`
- `capturas`: capturas de pantalla del procedimiento
- `informe`: informe en PDF
