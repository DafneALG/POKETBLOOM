# Investigación, arquitectura y fases de diseño · PokéBloom

**Alumno/a:** Alcántara González Ruth Dafne  
**Asignatura:** Diseño y Desarrollo de Interfaces Móviles  
**Institución:** Tecnológico de Estudios Superiores del Oriente del Estado de México  
**Fecha:** diciembre de 2026

## 1. Investigación y necesidades del usuario
Una Pokédex móvil presenta un catálogo amplio de especies. En la versión didáctica original el Spinner nacional agrupa todos los registros; la experiencia mejora cuando se incorpora una estructura visual clara, filtros combinados y consulta básica sin red.

Se investigaron componentes **Material 3** (tarjetas, campos de texto, botones, roles de color, Chips), el color dinámico **Material You**, el control **Spinner** y sus adaptadores, la API de **MediaWiki** y la persistencia con **JSON y AtomicFile**.

**Objetivo:** diseñar una interfaz atractiva con acceso ágil a nombres, números y tipos de Pokémon, manteniendo la posibilidad de consultar fichas WikiDex en línea.

## 2. Concepto visual y criterios de diseño
**Identidad visual:** Interfaz pastel con cabecera ilustrada, tarjetas suaves, espacios amplios, navegación por pasos y ficha de Pokémon centrada.

- Lectura jerarquizada: encabezado, búsqueda, filtros, selección, estado.
- Componentes táctiles con altura mínima adecuada y áreas de desplazamiento.
- Colores principales en recursos de tema y adaptación dinámica donde está disponible.
- La ficha mantiene número, nombre, imagen, tipos y acceso a WikiDex.
- Claridad de estados de carga, lista guardada y problemas de conexión.

## 3. Boceto (sketch)
![Boceto](diseno/01_boceto.png)

El boceto organiza los principales bloques antes de trabajar a detalle medidas y componentes.

## 4. Esquema estructural (wireframe)
![Wireframe](diseno/02_wireframe.png)

Se establece el orden de navegación vertical, la agrupación de controles y la posición de las acciones de la ficha.

## 5. Maquetado visual (mockup)
![Mockup](diseno/03_mockup.png)

El mockup representa la propuesta visual final **previa a la ejecución**. No debe presentarse como captura real del emulador.

## 6. Arquitectura del proyecto
```mermaid
flowchart TD
    P["PokedexApp: Material You"] --> M["MainActivity: eventos y UI"]
    M --> B["Buscador y filtros"]
    B --> S["PokemonSpinnerAdapter"]
    M --> K["PokedexCache: almacenamiento JSON"]
    M --> W["WikiDexCliente: HTTP"]
    W --> D["API de WikiDex"]
    S --> F["PopupWindow: ficha"]
    F --> W
```

**Capas:** Interfaz Android en XML; lógica de presentación en MainActivity; acceso a datos remotos en WikiDexCliente; persistencia local en PokedexCache. Se evitan peticiones de red al cambiar filtros.

## 7. Propuestas de mejora sobre la práctica original
| Mejora | Antes | Propuesta aplicada |
|---|---|---|
| Interfaz | Presentación didáctica inicial | Diseño Bloom Edition con distribución propia y ficha adaptada |
| Búsqueda y Spinner | Catálogo extenso en un solo selector | Filtro por generaciones + tipos y actualización local de opciones |
| Caché y actualización | Consulta de lista en línea | JSON persistente y sincronización cuando hay conexión |

## 8. Pruebas de aceptación para realizar en Android Studio
| Prueba | Resultado esperado | Estado |
|---|---|---|
| Iniciar aplicación | Pantalla de PokéBloom sin errores y lista descargada | Pendiente de ejecutar |
| Filtrar por Kanto y Fuego | Mostrar solo especies que cumplen ambos criterios | Pendiente de ejecutar |
| Buscar por número | Selección correspondiente y ficha | Pendiente de ejecutar |
| Sin Internet | Recuperar registros básicos guardados | Pendiente de ejecutar |
| Reconectar y pulsar recargar | Actualización de lista y marca temporal | Pendiente de ejecutar |
| Cambiar paleta Material You | Diferentes roles dinámicos en controles compatibles | Pendiente de capturas |

**Limitación conocida:** las imágenes y descripciones no se incluyen en la caché de catálogo.

## 9. Capturas de la implementación
Ver [instrucciones para evidencias reales](evidencias/README.md). Deben tomarse de esta compilación del proyecto, no de la interfaz de otra persona.

## 10. Conclusiones previstas
El diseño propuesto prioriza la legibilidad, la selección rápida por filtros y la continuidad de la consulta mediante caché. La validación y conclusiones finales deben actualizarse después de ejecutar el proyecto y comprobar los casos descritos.

## 11. Fuentes de consulta
- [Práctica original — mokosoft](https://github.com/mokosoft/P_Spinner_pokedex)
- [Material Design 3](https://m3.material.io/)
- [Color dinámico en Android](https://developer.android.com/develop/ui/views/theming/dynamic-colors)
- [MediaWiki API](https://www.mediawiki.org/wiki/API:Main_page)
- [Android AtomicFile](https://developer.android.com/reference/android/util/AtomicFile)
- [WikiDex](https://www.wikidex.net/)
- [Pokédex Evolution — versión de referencia](https://github.com/giovas128-2/Pokedex-Evolution)
