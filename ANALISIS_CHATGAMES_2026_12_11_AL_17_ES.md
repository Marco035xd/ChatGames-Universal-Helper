# ChatGames: registros del 11 al 17 de diciembre de 2026

## Alcance

Se leyó completo el ZIP local `2026-12-11-1.log.zip`, que contiene 15 archivos `.log.gz` y 37 902 líneas descomprimidas. Nueve nombres corresponden al período del 7 al 11 de diciembre ya documentado en [la revisión anterior](ANALISIS_CHATGAMES_2026_12_07_AL_11_ES.md). Las seis entradas posteriores suman 9 524 líneas y 12 rondas completas.

SHA-256 del ZIP `2292ef02ecb511af30e6f3eeffffcd1ee819b465b7ce8ea4d6c705d257bd0053`.

| Archivo | Líneas | Rondas |
| --- | ---: | ---: |
| `2026-12-11-1.log.gz` | 2574 | 0 |
| `2026-12-12-1.log.gz` | 900 | 1 |
| `2026-12-13-1.log.gz` | 6753 | 8 |
| `2026-12-14-1.log.gz` | 221 | 0 |
| `2026-12-14-2.log.gz` | 483 | 0 |
| `2026-12-15-1.log.gz` | 429 | 1 |
| `2026-12-17-1.log.gz` | 738 | 2 |

Los archivos de los días 12 a 17 contienen seis rondas de Trivia y seis de Matemáticas. Se cotejaron los encabezados, preguntas y resultados `[System] [CHAT]`. Los mensajes de jugadores no se usan como confirmación. Se omitieron los nombres de los ganadores.

## Preguntas incorporadas

| Archivo | Inicio de ronda / resultado (líneas) | Nivel | Pregunta | Respuesta |
| --- | --- | --- | --- | --- |
| `2026-12-12-1.log.gz` | 790 / 798 | Fácil | ¿Cuántos segundos forman un minuto? | **60** |
| `2026-12-13-1.log.gz` | 252 / 267 | Experto | ¿Qué estrella es la más cercana al Sol? | **Próxima Centauri** |
| `2026-12-13-1.log.gz` | 1147 / 1158 | Fácil | ¿Cuál es la capital de Argentina? | **Buenos Aires** |
| `2026-12-13-1.log.gz` | 1483 / 1495 | Normal | ¿Cuántos bits tiene una dirección IPv4, 16, 32 o 64? | **32** |
| `2026-12-13-1.log.gz` | 6575 / 6636 | Experto | ¿Cómo se escribe el número decimal 7 en binario? | **111** |


El banco pasa de 156 a 161 preguntas. «¿Qué documento se utiliza para viajar internacionalmente y acreditar identidad?» confirma **Pasaporte** y ya estaba incluida, por lo que no se duplica. La respuesta «Próxima Centauri» se conserva tal como la anunció el servidor.

## Matemáticas

Las operaciones siguen resolviéndose mediante el analizador matemático.

| Archivo | Inicio de ronda / resultado (líneas) | Nivel | Expresión | Resultado |
| --- | --- | --- | --- | --- |
| `2026-12-13-1.log.gz` | 525 / 538 | Experto | `9 × 6 - 8` | **46** |
| `2026-12-13-1.log.gz` | 765 / 774 | Experto | `60 ÷ 6 + 11` | **21** |
| `2026-12-13-1.log.gz` | 1677 / 1704 | Experto | `(9 + 8) × 7` | **119** |
| `2026-12-13-1.log.gz` | 1866 / 1885 | Experto | `10 × 9 - 17` | **73** |
| `2026-12-17-1.log.gz` | 290 / 307 | Fácil | `66 - 19` | **47** |
| `2026-12-17-1.log.gz` | 677 / 689 | Fácil | `78 - 49` | **29** |

## Comprobación

`src/test/resources/server-rounds-1411.json` reproduce las doce rondas con referencias a las líneas originales y resultados sin nombres. Las pruebas comprueban detección, resolución, niveles, deduplicación, cancelación de respuestas pendientes y conservación de preferencias y archivos personales. Los 5 niveles Fácil, 1 Normal y 6 Experto corresponden a los anuncios del servidor.

Se prepara el JAR dentro del proyecto. La instancia de Minecraft se conserva sin cambios.


### SHA-256 del contenido descomprimido

| Archivo | SHA-256 |
| --- | --- |
| `2026-12-12-1.log.gz` | `f602e10e7cc73e51a49f425b8d44dabbded2737c56feb32012c2ef7d91e81d93` |
| `2026-12-13-1.log.gz` | `2f9641e0f7517ec26154d3583fe0641212604e0d70975eb35119458ecbf36377` |
| `2026-12-15-1.log.gz` | `b11d5f5b917aaf7d907ceafef0f7814a637838e327a7eeab61446ae5a3fac925` |
| `2026-12-17-1.log.gz` | `2cea26d602b834406308b6eddcc81ce82ba45321ca5c08d444626f79094c6f19` |
