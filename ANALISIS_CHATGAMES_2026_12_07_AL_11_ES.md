# ChatGames: registros del 7 al 11 de diciembre de 2026

## Fuentes y alcance

Se revisaron exclusivamente los **nueve archivos proporcionados**, con **28378 líneas físicas** en total. Se encontraron **31 rondas completas**: **15 de Trivia y 16 de Matemáticas**, todas con respuesta confirmada por el anuncio del servidor. No hay rondas incompletas ni respuestas en conflicto con el banco anterior.

| Archivo | Líneas | Rondas | Trivia | Matemáticas |
| --- | ---: | ---: | ---: | ---: |
| `2026-12-07-1.log.gz` | 17 | 0 | 0 | 0 |
| `2026-12-07-2.log.gz` | 309 | 0 | 0 | 0 |
| `2026-12-07-3.log.gz` | 380 | 1 | 0 | 1 |
| `2026-12-08-1.log.gz` | 506 | 1 | 0 | 1 |
| `2026-12-08-2.log.gz` | 920 | 2 | 1 | 1 |
| `2026-12-09-1.log.gz` | 568 | 1 | 0 | 1 |
| `2026-12-10-1.log.gz` | 5677 | 2 | 1 | 1 |
| `2026-12-10-2.log.gz` | 17427 | 24 | 13 | 11 |
| `2026-12-11-1.log.gz` | 2574 | 0 | 0 | 0 |

Los niveles anunciados son **12 Fácil, 13 Normal y 6 Experto**. Los archivos del día 11 y los dos primeros del día 7 no contienen anuncios de ChatGames; no se extraen preguntas de las conversaciones de jugadores.

## Preguntas incorporadas

Se añaden **12 preguntas distintas** al banco de 1.4.9, que pasa de **144 a 156**. Se conserva la escritura exacta de las respuestas confirmadas, incluidos tildes, espacios y mayúsculas.

| Archivo | Hora | Nivel | Pregunta | Respuesta | Líneas: pregunta / resultado |
| --- | --- | --- | --- | --- | --- |
| `2026-12-08-2.log.gz` | 17:40:51 | Normal | ¿Cómo se llama un polígono de diez lados? | **Decágono** | 712 / 728 |
| `2026-12-10-1.log.gz` | 09:16:21 | Normal | ¿Qué división celular produce dos células iguales, mitosis o meiosis? | **Mitosis** | 2527 / 2534 |
| `2026-12-10-2.log.gz` | 11:48:25 | Experto | ¿Giovanni Boccaccio escribió el Decamerón o el Infierno? | **Decamerón** | 312 / 319 |
| `2026-12-10-2.log.gz` | 11:56:26 | Fácil | ¿Por qué punto cardinal sale el Sol aproximadamente? | **Este** | 464 / 471 |
| `2026-12-10-2.log.gz` | 12:20:27 | Normal | ¿En qué cordillera se encuentra el Everest? | **Himalaya** | 9379 / 9387 |
| `2026-12-10-2.log.gz` | 12:28:28 | Fácil | ¿Cuántas caras tiene un cubo? | **6** | 14803 / 14809 |
| `2026-12-10-2.log.gz` | 12:36:28 | Fácil | ¿Cuántos días tiene febrero en un año no bisiesto? | **28** | 14898 / 14904 |
| `2026-12-10-2.log.gz` | 12:52:28 | Normal | ¿Qué unidad de fuerza se abrevia N? | **Newton** | 15092 / 15100 |
| `2026-12-10-2.log.gz` | 13:32:31 | Normal | ¿Qué células de la sangre transportan la mayor parte del oxígeno? | **Glóbulos rojos** | 15773 / 15781 |
| `2026-12-10-2.log.gz` | 14:04:33 | Experto | ¿Cuál es la dirección física de una tarjeta de red, IP o MAC? | **MAC** | 16175 / 16182 |
| `2026-12-10-2.log.gz` | 14:28:35 | Experto | ¿Cuántas diagonales tiene en total un cuadrilátero? | **2** | 16736 / 16742 |
| `2026-12-10-2.log.gz` | 14:44:37 | Fácil | ¿Cuál es la capital de Italia? | **Roma** | 17111 / 17121 |

La nueva pregunta «¿Qué división celular produce dos células iguales, mitosis o meiosis?» aparece dos veces: `2026-12-10-1.log.gz`, líneas **2527 / 2534**, y `2026-12-10-2.log.gz`, líneas **15495 / 15502**. Ambas confirman **Mitosis**; se incorpora una sola vez. Es una formulación distinta de la pregunta sobre mitosis ya incluida anteriormente.

## Preguntas ya incorporadas

| Archivo | Hora | Pregunta | Respuesta | Líneas: pregunta / resultado |
| --- | --- | --- | --- | --- |
| `2026-12-10-2.log.gz` | 12:44:28 | ¿Cuántas ruedas tiene una bicicleta común? | **2** | 14975 / 14981 |
| `2026-12-10-2.log.gz` | 13:56:33 | ¿Qué figura redonda tiene todos sus puntos a igual distancia del centro? | **Circunferencia** | 16067 / 16074 |

## Retos matemáticos verificados

Se mantiene el cálculo mediante el solucionador matemático; las operaciones no se añaden como preguntas de Trivia.

| Archivo | Hora | Nivel | Expresión | Respuesta confirmada | Líneas: pregunta / resultado |
| --- | --- | --- | --- | --- | --- |
| `2026-12-07-3.log.gz` | 10:30:02 | Fácil | `98 - 31` | **67** | 299 / 305 |
| `2026-12-08-1.log.gz` | 13:40:27 | Fácil | `71 - 30` | **41** | 274 / 282 |
| `2026-12-08-2.log.gz` | 17:32:50 | Normal | `162 - 15` | **147** | 455 / 467 |
| `2026-12-09-1.log.gz` | 19:24:58 | Normal | `51 + 37` | **88** | 386 / 394 |
| `2026-12-10-1.log.gz` | 09:24:21 | Fácil | `46 + 35` | **81** | 2589 / 2596 |
| `2026-12-10-2.log.gz` | 12:04:26 | Normal | `83 - 15` | **68** | 606 / 617 |
| `2026-12-10-2.log.gz` | 12:12:26 | Fácil | `23 + 32` | **55** | 740 / 748 |
| `2026-12-10-2.log.gz` | 13:00:29 | Experto | `9 × 10 + 10` | **100** | 15220 / 15226 |
| `2026-12-10-2.log.gz` | 13:08:29 | Experto | `5 × 4 + 9` | **29** | 15341 / 15350 |
| `2026-12-10-2.log.gz` | 13:24:31 | Normal | `54 + 53` | **107** | 15652 / 15658 |
| `2026-12-10-2.log.gz` | 13:40:32 | Fácil | `63 + 14` | **77** | 15891 / 15899 |
| `2026-12-10-2.log.gz` | 13:48:32 | Experto | `10 × 4 - 14` | **26** | 15981 / 15988 |
| `2026-12-10-2.log.gz` | 14:12:34 | Normal | `110 - 24` | **86** | 16383 / 16396 |
| `2026-12-10-2.log.gz` | 14:20:34 | Normal | `106 + 68` | **174** | 16586 / 16593 |
| `2026-12-10-2.log.gz` | 14:36:36 | Fácil | `80 + 42` | **122** | 16922 / 16930 |
| `2026-12-10-2.log.gz` | 14:52:38 | Normal | `64 + 44` | **108** | 17326 / 17332 |

## Compatibilidad y tiempos

Los anuncios conservan el formato reconocido: encabezado «MINIJUEGO», dificultad, pregunta o expresión y plazo de 60 segundos. El resultado mantiene «Jugador respondió … en … s.». No hace falta modificar los detectores ni crear nuevas categorías.

Hay operaciones cortas etiquetadas como **Experto**, por ejemplo `9 × 10 + 10`, `5 × 4 + 9` y `10 × 4 - 14`. Se respeta el nivel que anuncia el servidor: usan el intervalo Experto de Matemáticas, sin reclasificarlas según su longitud.

Los **25 intervalos consecutivos dentro de cada archivo** van de **480 a 481 segundos**, con media de **480.56 s**. No se calculan intervalos entre sesiones diferentes. Se conserva el contador y el intervalo personal elegido por el usuario.

Las nuevas respuestas están en el recurso incluido en el JAR. Las instalaciones existentes reciben el banco actualizado sin sobrescribir `trivia.json`, cachés, perfiles ni tiempos por dificultad. No se cambia la revisión de configuración. Se conservan el interruptor GG / a y los enlaces de bienvenida.

## Verificación y entrega

Se añade `src/test/resources/server-rounds-1410.json` con las **31 rondas**, sus preguntas, respuestas, niveles y referencias a las líneas. Los nombres de ganadores se sustituyen por «Jugador». No se incluyen logs completos, conversaciones, direcciones de servidores ni datos de sesión.

Las pruebas reproducen detección, resolución, anuncios de resultado, deduplicación del chat y del log, cancelación de respuestas pendientes y conservación de archivos personales. El corpus también cubre las operaciones cortas de Experto y las preguntas largas sin sangría.

**Validación:** compilación y 151 pruebas JUnit aprobadas. La 1.4.10 se prepara dentro del proyecto; no se sustituye la 1.4.9 instalada. El código se publica en GitHub y el JAR permanece preparado localmente. No se conecta al servidor remoto ni se inicia Minecraft para esta actualización de datos.
