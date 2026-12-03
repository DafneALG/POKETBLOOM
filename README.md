# PokéBloom · Pokédex Android
### Diseño de Interfaces Móviles — TESOEM
**Nombre:** Alcántara González Ruth Dafne  
**Perfil GitHub:** https://github.com/DafneALG  
**Grupo:** Por completar  
**Fecha límite:** 17 de diciembre de 2026

## Presentación
**PokéBloom** es una variante visual de una Pokédex en Android Studio, creada con **Java**, **XML**, **Material Design 3** y soporte de **Material You**. Permite consultar especies de WikiDex, buscar por nombre o número, combinar generación con tipo y conservar un catálogo básico en caché para usarlo sin conexión.

## Vista del diseño propuesto
![Mockup del proyecto](docs/diseno/03_mockup.png)
**Nota:** la imagen anterior es una **maqueta**, no una captura de una app ejecutándose. Las capturas reales deben añadirse tras probarla en Android Studio.

## Propuesta de diseño propia
Interfaz pastel con cabecera ilustrada, tarjetas suaves, espacios amplios, navegación por pasos y ficha de Pokémon centrada.

## Tres mejoras de la práctica de referencia
1. **Interfaz:** diseño de pantalla principal, PopupWindow y desplegables con el estilo visual Bloom Edition.
2. **Filtrado de búsqueda:** los controles de generación y tipo restringen el Spinner de Pokémon en memoria; se mantiene la búsqueda por nombre o número nacional.
3. **Caché y actualización:** almacenamiento local JSON con `AtomicFile`; lectura offline del número, nombre y tipos; actualización manual y comprobación automática a las 24 horas con conexión.

**Alcance:** la caché no conserva imágenes ni descripciones de las fichas, que requieren conexión a WikiDex.

## Investigación y evidencias
- [Investigación, arquitectura y metodología](docs/INVESTIGACION_ARQUITECTURA.md)
- [Boceto](docs/diseno/01_boceto.png)
- [Wireframe](docs/diseno/02_wireframe.png)
- [Mockup](docs/diseno/03_mockup.png)
- [Capturas del emulador: instrucciones](docs/evidencias/README.md)

## Abrir en Android Studio
1. Descomprimir o clonar la carpeta del proyecto.
2. Abrirla desde **Android Studio > File > Open** (seleccionar la carpeta donde está `build.gradle.kts`).
3. Sincronizar Gradle; se declara **AGP 9.3.0**, Gradle 9.5 y Java 17. Deben estar instalados los componentes del Android SDK (compileSdk 36).
4. Ejecutar en un dispositivo/emulador Android y comprobar búsqueda, filtro combinado, ficha y caché sin Internet.

## Arquitectura
```mermaid
flowchart LR
   V["Pantalla Material 3"] --> A["MainActivity"]
   A --> F["Filtros en memoria"]
   F --> S["Spinner"]
   A --> C["PokedexCache JSON"]
   A --> W["WikiDexCliente"]
   W --> API["WikiDex / MediaWiki"]
```

## Tecnologías
Android Studio · Java 17 · XML · Material Components 1.14.0 · Material You · `AtomicFile` · API MediaWiki · GitHub.

## Créditos y procedencia
Basado en la [práctica original P_Spinner_pokedex](https://github.com/mokosoft/P_Spinner_pokedex) del profesor **Gustavo Moisés Romero González**, y en el [prototipo colaborativo Pokédex Evolution](https://github.com/giovas128-2/Pokedex-Evolution) usado como referencia para la lógica de filtros y caché. La nueva propuesta visual y su documentación están adaptadas para Alcántara González Ruth Dafne. La persona que publique el proyecto debe revisarlo y validar su ejecución antes de entregarlo como trabajo académico.

Datos, textos e imágenes obtenidos de [WikiDex](https://www.wikidex.net/); atribución CC BY-SA 3.0 según se indica en la aplicación.
