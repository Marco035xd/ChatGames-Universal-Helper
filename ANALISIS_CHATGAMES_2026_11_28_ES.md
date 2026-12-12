# ChatGames: registros del 27 y 28 de noviembre de 2026

## Fuentes y alcance

Se revisaron únicamente los tres archivos proporcionados: `2026-11-27-6.log.gz` (**424 líneas**), `2026-11-28-1.log.gz` (**1420 líneas**) y `2026-11-28-2.log.gz` (**6562 líneas**). Son **8406 líneas y 28 rondas completas**: 14 de Trivia y 14 de Matemáticas. El archivo del día 27 no contiene rondas completas; los del día 28 contienen 5 y 23, respectivamente.

Los niveles son **12 Fácil, 9 Normal y 7 Experto**. Hay **27 rondas con ganador y una con tiempo agotado y respuesta revelada**. Se añaden **11 preguntas nuevas** frente a 1.4.7: el banco pasa de **133 a 144 preguntas**. Tres rondas de Trivia ya estaban incorporadas: Madrid en dos rondas y Sólido en una. No se duplican ni se sustituyen sus respuestas.

Solo se utilizan anuncios del servidor para confirmar respuestas. El corpus `src/test/resources/server-rounds-148.json` conserva pregunta, respuesta, nivel, tipo de cierre y referencias a las líneas. Los ganadores se sustituyen por «Jugador». No se publican registros completos, conversaciones ni los datos de la bienvenida local.

## Preguntas incorporadas

| Archivo | Hora | Nivel | Pregunta | Respuesta | Líneas: pregunta / resultado |
| --- | --- | --- | --- | --- | --- |
| `2026-11-28-1.log.gz` | 08:45:22 | Experto | ¿Cuántos grados suman los ángulos interiores de un octágono plano? | **1080** | 454 / 488 |
| `2026-11-28-1.log.gz` | 08:53:23 | Normal | ¿Cuál es el símbolo químico del sodio? | **Na** | 634 / 644 |
| `2026-11-28-1.log.gz` | 09:01:25 | Fácil | ¿Qué documento se utiliza para viajar internacionalmente y acreditar identidad? | **Pasaporte** | 816 / 823 |
| `2026-11-28-2.log.gz` | 12:13:41 | Normal | ¿Cómo se llama el proceso por el que una célula se divide en dos células hijas genéticamente iguales? | **Mitosis** | 625 / 634 |
| `2026-11-28-2.log.gz` | 13:01:43 | Normal | ¿Cuántos bytes forman un kibibyte? | **1024** | 2085 / 2105 |
| `2026-11-28-2.log.gz` | 13:09:43 | Normal | ¿Cuál es la capital de Colombia? | **Bogotá** | 2295 / 2305 |
| `2026-11-28-2.log.gz` | 14:05:49 | Experto | ¿Cuántas diagonales tiene un dodecágono convexo? | **54** | 4391 / 4420 |
| `2026-11-28-2.log.gz` | 14:21:50 | Experto | ¿Cómo se llama el proceso que produce ARN a partir de ADN? | **Transcripción** | 5114 / 5132 |
| `2026-11-28-2.log.gz` | 14:29:50 | Fácil | ¿Qué tecla se utiliza habitualmente para insertar un espacio al escribir? | **Espacio** | 5425 / 5434 |
| `2026-11-28-2.log.gz` | 14:53:53 | Normal | ¿Quién escribió Hamlet? | **William Shakespeare** | 6262 / 6273 |
| `2026-11-28-2.log.gz` | 15:01:54 | Experto | ¿Qué unidad del SI mide la densidad de flujo magnético? | **Tesla** | 6523 / 6537 |

## Preguntas ya incorporadas

| Archivo | Hora | Pregunta | Respuesta | Líneas: pregunta / resultado |
| --- | --- | --- | --- | --- |
| `2026-11-28-1.log.gz` | 09:09:26 | ¿Cuál es la capital de España? | **Madrid** | 1027 / 1036 |
| `2026-11-28-2.log.gz` | 13:17:44 | ¿En qué estado físico se encuentra el hielo? | **Sólido** | 2508 / 2516 |
| `2026-11-28-2.log.gz` | 13:33:45 | ¿Cuál es la capital de España? | **Madrid** | 3037 / 3047 |

## Retos matemáticos verificados

| Archivo | Hora | Nivel | Expresión | Respuesta confirmada | Cierre | Líneas: pregunta / resultado |
| --- | --- | --- | --- | --- | --- | --- |
| `2026-11-28-1.log.gz` | 09:17:28 | Normal | `1453 - 357` | **1096** | Ganador | 1239 / 1252 |
| `2026-11-28-2.log.gz` | 12:05:40 | Fácil | `32 - 29` | **3** | Ganador | 434 / 444 |
| `2026-11-28-2.log.gz` | 12:21:41 | Experto | `(540 ÷ 9 + 27) × (8 + 7)` | **1305** | Tiempo agotado | 848 / 879 |
| `2026-11-28-2.log.gz` | 12:29:41 | Experto | `(312 ÷ 6 + 17) × (13 + 11)` | **1656** | Ganador | 1030 / 1049 |
| `2026-11-28-2.log.gz` | 12:37:42 | Fácil | `29 + 34` | **63** | Ganador | 1263 / 1273 |
| `2026-11-28-2.log.gz` | 12:45:42 | Normal | `720 - 406` | **314** | Ganador | 1530 / 1538 |
| `2026-11-28-2.log.gz` | 12:53:43 | Fácil | `79 - 43` | **36** | Ganador | 1813 / 1823 |
| `2026-11-28-2.log.gz` | 13:25:44 | Fácil | `56 + 6` | **62** | Ganador | 2736 / 2743 |
| `2026-11-28-2.log.gz` | 13:41:46 | Normal | `22 × 37` | **814** | Ganador | 3343 / 3356 |
| `2026-11-28-2.log.gz` | 13:49:47 | Fácil | `10 + 25` | **35** | Ganador | 3644 / 3651 |
| `2026-11-28-2.log.gz` | 13:57:48 | Fácil | `47 - 33` | **14** | Ganador | 3968 / 3976 |
| `2026-11-28-2.log.gz` | 14:13:49 | Normal | `734 + 394` | **1128** | Ganador | 4772 / 4799 |
| `2026-11-28-2.log.gz` | 14:37:51 | Fácil | `96 - 12` | **84** | Ganador | 5701 / 5708 |
| `2026-11-28-2.log.gz` | 14:45:52 | Experto | `(1104 ÷ 12 - 16) × 13 + 530 ÷ 10` | **1041** | Ganador | 6001 / 6015 |

## Cierre por tiempo agotado

En `2026-11-28-2.log.gz`, la ronda de las **12:21:41** termina a las **12:22:41**, línea **879**, con **«Terminó el tiempo. Respuesta: 1305.»**. Se reconoce este aviso como cierre sin ganador y se extrae la respuesta revelada. Se cancelan los envíos pendientes, se finaliza el historial y se programa `a` si los mensajes de final de ronda están activados. No se interpreta como una victoria propia.

La expresión `(540 ÷ 9 + 27) × (8 + 7)` se resuelve localmente como **1305**, coincidiendo con lo revelado. No se crea una pregunta de Trivia a partir de esta operación. Los anuncios de jugadores y los avisos locales siguen excluidos.

## Compatibilidad e intervalo

Los **26 pares consecutivos dentro de cada archivo** tienen intervalos de **480 a 482 segundos**, con media de **480.77 s**. No se calcula un intervalo entre sesiones separadas. Se conserva la estimación inicial de **08:01** y cualquier intervalo elegido por el usuario.

Se conservan tiempos por categoría y nivel, perfiles, juegos pausados, contador, mensajes GG / a, bienvenida y respuestas personales. Las nuevas preguntas se incluyen como recurso y llegan a instalaciones existentes sin reemplazar los archivos personales. No se cambia la revisión de configuración.

## Verificación y entrega

**148 pruebas JUnit aprobadas.** Las pruebas de registros recientes también reproducen estas 28 rondas, incluidas las 14 de Matemáticas. La prueba de cierre sin ganador cubre el nuevo aviso real, comprueba la respuesta revelada y el envío único de `a`. Se mantienen las comprobaciones de conservación de preferencias, perfiles, archivos personales, deduplicación y cancelación.

El JAR 1.4.8 se prepara dentro del proyecto. No se sustituye la versión 1.4.7 instalada ni se publica esta preparación en GitHub. No se realizó conexión al servidor remoto ni una nueva comprobación visual; el banco, los detectores y sus recorridos se validan mediante las pruebas.
