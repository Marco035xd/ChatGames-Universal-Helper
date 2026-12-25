<a id="inicio"></a>

<p align="center">
  <img src="docs/images/infection-logo.png" alt="Logo de Infection" width="240" />
</p>

<h1 align="center">ChatGames Infection Server</h1>

<p align="center">
  Tu centro de control para los minijuegos de Infection.<br />
  Resuelve los retos del chat, ajusta tus tiempos y prepara tus perfiles.<br />
  <strong>Un mod de cliente para Minecraft Java 26.2 con Fabric.</strong>
</p>

<p align="center">
  <a href="https://github.com/Marco035xd/ChatGames-Universal-Helper/releases/tag/v1.4.3"><img alt="Versión 1.4.3" src="https://img.shields.io/badge/versi%C3%B3n-1.4.3-81e5d7?style=flat-square&amp;labelColor=172535" /></a>
  <img alt="Minecraft Java 26.2" src="https://img.shields.io/badge/Minecraft-26.2-8be0ad?style=flat-square&amp;labelColor=172535" />
  <img alt="Fabric" src="https://img.shields.io/badge/loader-Fabric-aec0cd?style=flat-square&amp;labelColor=172535" />
  <img alt="Java 25 o superior" src="https://img.shields.io/badge/Java-25%2B-ffcf70?style=flat-square&amp;labelColor=172535" />
  <a href="#verificacion"><img alt="120 pruebas aprobadas en 1.4.3" src="https://img.shields.io/badge/pruebas_en_1.4.3-120_aprobadas-81e5d7?style=flat-square&amp;labelColor=172535" /></a>
  <a href="LICENSE"><img alt="Licencia MIT del código" src="https://img.shields.io/badge/c%C3%B3digo-MIT-aec0cd?style=flat-square&amp;labelColor=172535" /></a>
</p>

<p align="center">
  <a href="https://github.com/Marco035xd/ChatGames-Universal-Helper/releases/download/v1.4.3/chatgames-infection-server-1.4.3.jar"><strong>↓ Descargar JAR 1.4.3</strong></a>
  &nbsp; · &nbsp;
  <a href="https://github.com/Marco035xd/ChatGames-Universal-Helper/releases">Todas las versiones</a>
  &nbsp; · &nbsp;
  <a href="CHANGELOG.md">Novedades</a>
</p>

<p align="center">
  <a href="#instalacion">Instalación</a> &nbsp; / &nbsp;
  <a href="#interfaz">Interfaz</a> &nbsp; / &nbsp;
  <a href="#minijuegos">Minijuegos</a> &nbsp; / &nbsp;
  <a href="#comandos">Comandos</a> &nbsp; / &nbsp;
  <a href="#desarrollo">Desarrollo</a>
</p>

---

## ✨ Un panel para toda la partida

### Trivia · 1.4.12

El banco incluye **171 preguntas**. Las diez nuevas proceden de los anuncios del 24 de diciembre de 2026. Entre ellas están la capital de Marruecos (**Rabat**), el valor hexadecimal de F (**15**) y la unidad de corriente eléctrica (**Amperio**). El mod también reconoce la etiqueta «(resto)» al final de las operaciones con `%`.

### 1.4.11

Se incorporan **5 preguntas nuevas de Trivia** con respuestas confirmadas en los registros del **12 al 17 de diciembre de 2026**. El banco llega a **161 preguntas**. **154 pruebas aprobadas.** Se verifican **12 rondas**, incluidas 6 de Matemáticas y una pregunta ya incluida. [Detalle de preguntas y fuentes](ANALISIS_CHATGAMES_2026_12_11_AL_17_ES.md).

### 1.4.10

Se incorporan **12 preguntas nuevas de Trivia** con respuestas confirmadas por el servidor en los nueve registros del **7 al 11 de diciembre de 2026**. El banco llega a **156 preguntas**. Se verifican las **31 rondas** de esos registros, incluidas 16 de Matemáticas, con los niveles que anuncia el servidor. **151 pruebas aprobadas.** [Detalle de preguntas y fuentes](ANALISIS_CHATGAMES_2026_12_07_AL_11_ES.md).

El JAR se prepara dentro del proyecto; la versión instalada continúa siendo **1.4.9** hasta que se solicite reemplazarla. Se conservan tiempos por nivel, perfiles, respuestas personales y el interruptor GG / a. La descarga pública destacada arriba sigue siendo 1.4.3.

### Versión local instalada · 1.4.9

En **G → Inicio** tienes el botón **GG / a: sí/no**, junto al tiempo general. Activa o desactiva los mensajes de final de ronda con un clic. El cambio se guarda al pulsar, se comparte con `/cgedit roundchat on/off/status` y se conserva al reiniciar. Desactivarlo cancela el mensaje pendiente y mantiene las respuestas a los minijuegos. La 1.4.9 está instalada localmente por petición expresa del usuario; su código está incluido en este repositorio.

Bienvenida privada al entrar a un mundo o servidor, con el diseño proporcionado para el proyecto:

```text
       INFECTION SERVER
¡Gracias por descargar el mod!
Autor: Marco035xd
GitHub: github.com/Marco035xd/ChatGames-Universal-Helper
G · Abrir menú │ H · Pausar
```

«INFECTION» aparece blanco y «SERVER» rojo oscuro, ambos en negrita. «Autor» es amarillo y «Marco035xd» rojo claro. Después de **GitHub**, gris, aparece la dirección completa del repositorio en turquesa, subrayada y pulsable. Los atajos son turquesa, «Abrir menú» rojo oscuro y «Pausar» amarillo. El enlace visible omite `https://`; al pulsarlo sigue abriendo el repositorio mediante HTTPS. **Abrir menú** también se puede pulsar: ejecuta el comando local `/cgedit gui` y abre la misma interfaz que G.

Se muestra una vez por conexión, después de cargar el mundo; no se repite al reaparecer o cambiar de dimensión. Solo se añade al chat local y no modifica el contador ni provoca respuestas automáticas.

### Mensajes al finalizar · 1.4.4

Al finalizar una ronda detectada y activa, el mod espera **entre 1.5 y 2 segundos** y envía un único mensaje al chat del servidor:

- **`GG`** si el servidor anuncia como ganador al jugador conectado.
- **`a`** si gana otro jugador o el servidor anuncia que se agotó el tiempo sin ganador, aunque el mod haya intentado responder.

El mensaje depende del resultado anunciado, no de haber enviado una respuesta. El chat en vivo y el log se deduplican. Pausar, desactivar la categoría, cargar un perfil, desconectarse, cerrar el cliente o detectar otro reto cancela el mensaje pendiente. No genera mensajes al usar el laboratorio o la simulación.

La función está activada inicialmente en esta versión y se controla con `/cgedit roundchat on`, `off` o `status`. «Avisos» sigue controlando solo las notificaciones locales. Los perfiles nuevos guardan el interruptor; los perfiles anteriores conservan su valor actual.

La 1.4.4 se instaló por petición expresa. Las nuevas preparaciones no sustituyen el mod de la instancia hasta que el usuario lo solicite. La descarga publicada destacada arriba sigue siendo 1.4.3.

| 🎛️ Configura a tu ritmo | 📚 Aprende de cada ronda |
| --- | --- |
| **Tiempos por dificultad.** Fácil, Media y Difícil en cada minijuego, con intervalos decimales y pasos de 0.1 s. | **Respuestas locales.** Trivia y palabras con datos confirmados y aprendizaje del resultado. |
| **Perfiles guardados.** Prepara tus ajustes, revisa sus valores y deshaz la última carga. | **Historial de 100 retos.** Pregunta, respuesta, dificultad y tiempo real del primer envío. |
| **Cuenta atrás.** Minutos y segundos hasta el próximo minijuego estimado. | **Laboratorio privado.** Prueba un reto sin enviar mensajes al servidor. |

<p align="center">
  <a href="docs/images/games-130.jpg"><img src="docs/images/games-130.jpg" alt="Pestaña Juegos: buscador, filtros, tarjetas e interruptores por minijuego" width="900" /></a><br />
  <sub>Busca un minijuego, configura su intervalo y activa o pausa sus respuestas.</sub>
</p>

<a id="instalacion"></a>

## 🚀 Empieza en cuatro pasos

1. **Cierra Minecraft** e instala Fabric y Fabric API para **26.2**.
2. Descarga [**chatgames-infection-server-1.4.3.jar**](https://github.com/Marco035xd/ChatGames-Universal-Helper/releases/download/v1.4.3/chatgames-infection-server-1.4.3.jar) y colócalo en `mods`.
3. Si estás actualizando, retira el JAR anterior y conserva `config/chatgames-universal-helper/`.
4. Entra al juego y pulsa **G** para abrir el centro de control.

> **Atajos:** `G` abre el panel · `H` pausa o reanuda las respuestas · `/cgedit gui` abre la misma interfaz.
>
> Puedes reasignarlos en **Opciones → Controles → ChatGames Infection Server**. Los atajos actúan mientras juegas sin otra pantalla abierta. Instala el JAR principal; `-sources.jar` contiene las fuentes para desarrolladores.

<details>
<summary><strong>Ver requisitos y funcionamiento del cliente</strong></summary>

| Componente | Versión |
| --- | --- |
| Minecraft Java | **26.2** |
| Java | **25 o superior** |
| Fabric Loader | **0.19.5 o superior** |
| Fabric API | Compilado con **0.161.0+26.2** |

El mod se instala en el cliente. La interfaz, los comandos `/cgedit` y los avisos `[CGH]` son locales; las respuestas automáticas se envían al chat del servidor. La interfaz permite que las respuestas sigan funcionando mientras está abierta y no pausa el mundo.

El repositorio y las descargas son públicos: puedes acceder al código y descargar el JAR sin iniciar sesión en GitHub.

</details>

<a id="interfaz"></a>

## 🖥️ Diseñado para usarlo dentro del juego

**Inicio → Juegos → Historial → Perfiles → Pruebas.** Cinco pestañas con navegación por teclado, descripciones al pasar el cursor y páginas que se adaptan al tamaño de tu ventana.

<table>
  <tr>
    <td width="50%" valign="top">
      <h3>Inicio · todo a la vista</h3>
      <a href="docs/images/dashboard-130.jpg"><img src="docs/images/dashboard-130.jpg" alt="Panel de inicio con resumen de retos, media de envío y contador" width="460" /></a>
      <p>Estado del mod, cuenta atrás, estadísticas y acceso a los ajustes principales.</p>
    </td>
    <td width="50%" valign="top">
      <h3>Perfiles · tus ajustes preparados</h3>
      <a href="docs/images/profiles-130.jpg"><img src="docs/images/profiles-130.jpg" alt="Perfiles con vista previa, aplicar, eliminar y deshacer" width="460" /></a>
      <p>Guarda hasta 32 perfiles, revisa su contenido y restaura la configuración anterior.</p>
    </td>
  </tr>
  <tr>
    <td width="50%" valign="top">
      <h3>Pruebas · resuelve antes de jugar</h3>
      <a href="docs/images/practice-130.jpg"><img src="docs/images/practice-130.jpg" alt="Laboratorio local resolviendo seis por siete con resultado 42" width="460" /></a>
      <p>Escribe un reto o carga un ejemplo. Obtén una solución local sin enviarla al chat.</p>
    </td>
    <td width="50%" valign="top">
      <h3>Historial · entiende cada envío</h3>
      <a href="docs/images/expert-131.jpg"><img src="docs/images/expert-131.jpg" alt="Detalle de una ronda Experto: respuesta 589, tiempo elegido y primer envío real" width="460" /></a>
      <p>Consulta la dificultad, la respuesta calculada, el tiempo real y el resultado anunciado.</p>
    </td>
  </tr>
</table>

<sub>Capturas del cliente de desarrollo: paneles de 1.3.0 y detalle de Experto de 1.3.1. Haz clic para ampliarlas. El logo superior es la imagen proporcionada para el proyecto.</sub>

<details>
<summary><strong>Historial, perfiles y pruebas: qué guardan y cómo funcionan</strong></summary>

**Historial.** Hasta 100 retos detectados durante la ejecución actual. Muestra pregunta, respuesta, fuente, estado, dificultad, espera elegida, primer envío real, cantidad de envíos y respuesta anunciada. La media incluye solo las rondas retenidas con algún envío. Los reintentos no cuentan como rondas nuevas.

«Enviada» indica que el cliente envió la respuesta; «Ronda finalizada» indica que se observó el cierre. Estos estados no confirman una victoria. El tiempo real incluye cola, cálculo y espera desde recibir el reto completo; no incluye el viaje de red ni el procesamiento del servidor. Al pausar las respuestas no registra retos nuevos. Al cerrar Minecraft se borra el historial.

**Perfiles.** Guardan tiempos generales, por categoría y por dificultad, juegos activos, HUD, avisos y ajustes del contador. Usa nombres de 1 a 24 letras minúsculas, números, `_` o `-`, hasta un máximo de 32 perfiles. Puedes ver sus ajustes antes de aplicarlos. La carga cancela respuestas pendientes y conserva la pausa general. «Deshacer carga» restaura el estado anterior, incluso tras reiniciar, y permite alternar entre los dos últimos estados.

Guardar nuevo conserva los perfiles existentes. Eliminar pide confirmación. Los perfiles se guardan en `config/chatgames-universal-helper/profiles/` y excluyen IA, claves, rutas de logs, diagnóstico y diccionarios. La escritura de configuración y perfiles utiliza archivos temporales y sustitución; un fallo de carga restaura los valores anteriores en memoria.

**Pruebas.** Matemáticas, ecuaciones, trivia, anagramas, palabras incompletas, inversión y reacción. El laboratorio usa el solucionador local, no consulta IA externa y no crea entradas en el historial.

</details>

<a id="minijuegos"></a>

## 🧩 Diez minijuegos, tiempos independientes

| Minijuego | Identificador | Qué resuelve |
| --- | --- | --- |
| 🔢 Matemáticas | `math` | Operaciones y expresiones con paréntesis. |
| 🧮 Ecuaciones | `variable` | Incógnitas con letras o símbolos. |
| 📖 Trivia | `trivia` | Preguntas del banco local y respuestas aprendidas. |
| 🔤 Ordenar palabras | `unscramble` | Anagramas conservando la capitalización. |
| ✍️ Completar palabras | `fillout` | Letras faltantes. |
| 🔄 Palabra invertida | `unreverse` | Inversión del texto solicitado. |
| ⚡ Reacción | `reaction` | Texto que pide el evento. |
| 🎲 Texto aleatorio | `random` | Texto respetando mayúsculas y minúsculas. |
| 🖱️ Clic en el chat | `clickable` | Componente pulsable del reto. |
| 🎯 Adivinar número | `guess_the_number` | Intentos ajustados con pistas de mayor o menor. |

### Tu intervalo, con precisión decimal

En **G → Juegos → elige una categoría** encontrarás cuatro ajustes independientes:

| Ajuste | Cuándo se usa |
| --- | --- |
| **Tiempo base** | Retos sin dificultad anunciada y niveles que usan la base. |
| **Fácil** | El servidor anuncia `(Fácil)`. |
| **Media (Normal)** | El servidor anuncia `(Normal)`. |
| **Difícil (Experto)** | El servidor anuncia `(Experto)`. |

Cada nivel admite **tiempo fijo**, **intervalo aleatorio** o **usar tiempo base**. La base puede heredar el tiempo general. Usa `2.1` o `2,1`, ajusta con **−0.1 / +0.1 s** y guarda rangos de **0 a 60 segundos**. Matemáticas y Trivia tienen valores separados, al igual que las otras ocho categorías.

El nivel se toma del anuncio del servidor: no se deduce de la longitud de la operación. Al actualizar, los niveles usan tus tiempos anteriores hasta que guardes un valor propio.

```text
/cgedit settime math easy random 2.1 2.9
/cgedit settime math normal random 5 8
/cgedit settime math expert random 20 30
/cgedit settime trivia expert 7.5
/cgedit settime math expert default
```

Los números son ejemplos de configuración. `default` elimina solo el intervalo propio del nivel indicado. Consulta los tres niveles con `/cgedit settime math`. Los comandos aceptan también `facil`, `media`, `medio`, `experto` y `dificil`.

<p align="center">
  <a href="docs/images/difficulty-140.png"><img src="docs/images/difficulty-140.png" alt="Matemáticas: tiempo base, Fácil con 2.1–2.9 s, Media usando la base y Experto con 20.1–30 s" width="900" /></a><br />
  <sub>Pantalla de 1.4.0 en el cliente de desarrollo. Los valores mostrados son ejemplos guardados durante la comprobación.</sub>
</p>

El tiempo cuenta desde la recepción del **reto completo**, incluyendo cola y cálculo local. Si el cálculo supera el intervalo, la respuesta sale al estar lista. La conexión y el servidor pueden afectar al tiempo que anuncian.

<details>
<summary><strong>Más sobre tiempos, herencia y cancelación</strong></summary>

- También acepta milisegundos, como `500ms`, y valores decimales con coma.
- El editor incluye tiempos fijos de 0, 1, 2, 3 y 5 s, y rangos de 0–1, 2.1–2.9 y 3–5 s. En Experto, el último acceso rápido es 20–30 s; solo se aplica al pulsar Guardar.
- Guardar aplica el cambio. Cancelar o Escape descarta la edición.
- La prioridad es **nivel propio → base del minijuego → general**. Cambiar una base conserva sus niveles propios. `settime math default` vuelve a heredar el general sin borrar los niveles; `settime math expert default` hace que solo Experto use la base.
- Editar un intervalo afecta a los próximos envíos; los ya programados conservan su tiempo. Pausar o cargar un perfil cancela los pendientes.
- Chat en vivo y registro se deduplican. Se eliminó la antigua espera de 350 ms o hasta 3 s para agrupar mensajes. Un reto partido espera el texto necesario para resolverlo.
- Para el tipo RANDOM: `settime random 2s` fija su tiempo; `settime random random 0s 1s` configura su rango; `settime random 0s 1s` configura el rango general.

</details>

## 🆕 En preparación: once preguntas nuevas · 1.4.8

Se revisaron **28 rondas** de los archivos del 27 y 28 de noviembre: 14 de Trivia y 14 de Matemáticas. Se incorporan once preguntas con respuesta confirmada; el banco local llega a **144 preguntas**.

| Nivel | Pregunta | Respuesta confirmada |
| --- | --- | --- |
| Experto | ¿Cuántos grados suman los ángulos interiores de un octágono plano? | **1080** |
| Normal | ¿Cuál es el símbolo químico del sodio? | **Na** |
| Fácil | ¿Qué documento se utiliza para viajar internacionalmente y acreditar identidad? | **Pasaporte** |
| Normal | ¿Cómo se llama el proceso por el que una célula se divide en dos células hijas genéticamente iguales? | **Mitosis** |
| Normal | ¿Cuántos bytes forman un kibibyte? | **1024** |
| Normal | ¿Cuál es la capital de Colombia? | **Bogotá** |
| Experto | ¿Cuántas diagonales tiene un dodecágono convexo? | **54** |
| Experto | ¿Cómo se llama el proceso que produce ARN a partir de ADN? | **Transcripción** |
| Fácil | ¿Qué tecla se utiliza habitualmente para insertar un espacio al escribir? | **Espacio** |
| Normal | ¿Quién escribió Hamlet? | **William Shakespeare** |
| Experto | ¿Qué unidad del SI mide la densidad de flujo magnético? | **Tesla** |

Tres rondas de Trivia ya estaban incorporadas y no se duplican. Los catorce problemas matemáticos coinciden con el motor local, incluido `(540 ÷ 9 + 27) × (8 + 7) → 1305`, cuya respuesta se reveló al agotarse el tiempo.

El aviso **«Terminó el tiempo. Respuesta: …»** cierra la ronda, cancela respuestas pendientes y activa el mensaje `a` cuando está habilitado. [Ver el análisis y las referencias](ANALISIS_CHATGAMES_2026_11_28_ES.md).

La preparación 1.4.8 permanece dentro del proyecto; la descarga publicada sigue siendo 1.4.3. Se mantienen las preguntas anteriores. [Análisis de la base publicada](ANALISIS_CHATGAMES_2026_11_26_2_ES.md).

## 🆕 Compatible con el nuevo sistema de Infection

Desde **1.3.1** se reconocen los niveles **Fácil, Normal y Experto** y el nuevo anuncio de resultado. El nivel aparece en el HUD, el historial y los comandos `last` e `history`. En **1.4.0** cada nivel dispone de su propio tiempo dentro de cada tipo de juego.

```text
✯ MINIJUEGO ✯
(Experto)
Resuelve este problema: 765 ÷ 9 × 6 + (104 - 25)

Respuesta local → 589
```

Las expresiones se extraen completas y conservan sus paréntesis y el orden de cálculo. El resultado «Jugador respondió 589 en 23.3 s.» permite cerrar la ronda, cancelar pendientes, aprender cuando corresponde y mostrar el contador restante.

**Base actualizada:** 4 preguntas nuevas de trivia, 5 anagramas exactos, 4 patrones incompletos y 1 palabra canónica, confirmados en los registros. [Ver el análisis del 23 de noviembre](ANALISIS_CHATGAMES_2026_11_23_ES.md).

## ⏱️ El próximo minijuego, en minutos y segundos

Desde **Inicio → Contador** activa la vista permanente o el aviso final de diez segundos, ajusta minutos, segundos, notas y volumen. La vista previa funciona con su propio reloj.

> **08:01 entre inicios.** Si una ronda termina a los 3 segundos, quedan aproximadamente **07:58** hasta el siguiente inicio estimado.

Cada inicio real vuelve a sincronizar la cuenta. Al entrar espera un reto; durante la ronda muestra «Minijuego en curso». Después presenta el tiempo restante. El contador tiene un interruptor independiente de las respuestas automáticas.

<details>
<summary><strong>Cómo se obtuvo el intervalo y qué precisión tiene</strong></summary>

Se analizaron 191 rondas y 176 pares consecutivos de noviembre: intervalos de 08:00 a 08:03 y media de 480.60 s. El valor inicial es 08:01. Las diez rondas del sistema nuevo mantuvieron intervalos de 08:00–08:01.

Es una estimación del cliente: un cambio del servidor, un evento manual o la latencia pueden alterar el siguiente inicio. Al vencer la cuenta, espera el próximo anuncio real. No inventa rondas sucesivas.

[Consultar el análisis de intervalos](ANALISIS_INTERVALOS_2026_11_ES.md).

</details>

<a id="comandos"></a>

## ⌨️ También desde el chat

La ayuda de `/cgedit help 1` a `/cgedit help 4` tiene autocompletado y comandos pulsables: haz clic para prepararlos en el chat antes de ejecutarlos.

| Para el día a día | Acción |
| --- | --- |
| `/cgedit gui` | Abre el centro de control. También acepta `menu`. |
| `/cgedit pause` · `/cgedit resume` | Pausa o reanuda las respuestas. También acepta `off` y `on`. |
| `/cgedit game trivia on` | Activa un tipo. Usa `off` para pausarlo. |
| `/cgedit settime trivia random 2.1 2.9` | Define un intervalo propio. |
| `/cgedit settime math expert random 20s 30s` | Define un intervalo para Matemáticas · Difícil (Experto). |
| `/cgedit history 1` · `/cgedit report` | Historial paginado y resumen de la sesión. |
| `/cgedit profile save infection` | Guarda tus ajustes en un perfil nuevo. |
| `/cgedit profile load infection` | Carga el perfil y cancela envíos pendientes. |
| `/cgedit countdown on` | Activa el contador. |

<details>
<summary><strong>Ver todos los comandos de configuración y diagnóstico</strong></summary>

| Comando | Acción |
| --- | --- |
| `/cgedit status` · `/cgedit last` | Estado del mod y último reto. |
| `/cgedit hud on` · `/cgedit hud off` | Panel del reto en pantalla. |
| `/cgedit stats on` · `/cgedit stats off` | Aviso local de respuesta enviada. |
| `/cgedit settime` | Consulta los tiempos configurados. |
| `/cgedit settime 0s` | Tiempo general sin espera añadida. |
| `/cgedit settime random 0s 1s` | Intervalo general de 0–1 s. |
| `/cgedit settime math default` | Hace que matemáticas herede el tiempo general. |
| `/cgedit settime math expert default` | Hace que solo Experto herede la base de Matemáticas. |
| `/cgedit profile list` | Lista los perfiles. |
| `/cgedit profile show infection` | Consulta sus valores. |
| `/cgedit profile undo` | Restaura la configuración anterior a la carga. |
| `/cgedit profile delete infection confirm` | Elimina el perfil elegido. |
| `/cgedit countdown off` | Apaga el contador. |
| `/cgedit countdown interval 8 1` | Intervalo de 8 minutos y 1 segundo. |
| `/cgedit countdown view full` | Cuenta permanente. |
| `/cgedit countdown view last10` | Aviso de los últimos diez segundos. |
| `/cgedit countdown sound on` · `sound off` | Activa o silencia las notas. |
| `/cgedit countdown sync 60` | Sincronización manual: faltan 60 s. |
| `/cgedit test math 6 * 7` | Prueba una solución local sin enviarla. |
| `/cgedit simulate <texto>` | Prueba la detección sin responder. |
| `/cgedit debug on` · `/cgedit debug off` | Detalles locales de detección y envío. |
| `/cgedit testlog` | Diagnóstico del registro. |
| `/cgedit cache stats` | Entradas guardadas. |
| `/cgedit ai status` | Estado de la IA opcional. |

</details>

<a id="verificacion"></a>

## 🧪 Comprobado con retos reales de los registros

**120 pruebas JUnit aprobadas en 1.4.3.** Incluyen las 328 rondas de octubre, las 26 de la actualización anterior y las 14 de los logs del 23 y 24 de noviembre, además de cancelación, deduplicación, aprendizaje, contador, perfiles y conservación de preferencias. Las diez rondas del día 23 ya estaban en el corpus anterior. Las pruebas de los registros recientes reproducen las 23 rondas del día 24, las 7 de los días 25 y 26 y las 16 del último archivo del día 26, además de comprobar disponibilidad tras actualizar, conservación de tiempos por dificultad y cancelación de pendientes. Se reutilizan las mismas tres pruebas de integración para las tres muestras. Los ocho casos de 1.4.0 verifican los niveles de las diez categorías, herencia, decimales, guardado, comandos, perfiles y selección de tiempos con anuncios reales.

La GUI de 1.4.0 se comprobó en Minecraft 26.2: apertura con G, tiempos independientes por nivel, guardado decimal, cancelación y separación de Matemáticas y Trivia. Esta comprobación se hizo en un mundo local.

El ejemplo Experto se reprodujo en un mundo local de Minecraft 26.2: respuesta **589**, espera elegida de **631 ms**, un envío a los **636 ms** y cierre con el nuevo formato. La conexión al servidor remoto Infection no formó parte de esta comprobación.

[Ver compilaciones en GitHub Actions](https://github.com/Marco035xd/ChatGames-Universal-Helper/actions/workflows/build.yml) · [Análisis del sistema nuevo](ANALISIS_CHATGAMES_2026_11_23_ES.md) · [Análisis de octubre](ANALISIS_LOGS_2026_10_ES.md) · [Análisis histórico](ANALISIS_LOGS_ES.md)

<details>
<summary><strong>Compatibilidad y datos locales</strong></summary>

La actualización mantiene las preferencias de 1.2.5 a 1.4.2: tiempos decimales, juegos pausados, perfiles, contador y respuestas personales. Los perfiles anteriores a 1.4.0 usan sus tiempos base en los tres niveles; los perfiles de 1.4.0 y posteriores conservan los intervalos propios por nivel. El nombre visible y el JAR pasan a **ChatGames Infection Server**; el identificador interno y la carpeta de configuración se conservan para mantener la compatibilidad. Los diccionarios y respuestas aprendidas conservan su prioridad. Las respuestas desconocidas o ambiguas pueden quedar sin enviar; la IA externa es opcional.

La configuración y los perfiles se guardan en `config/chatgames-universal-helper/`. El historial es temporal. No se distribuyen registros completos, conversaciones, configuraciones privadas ni mundos de pruebas.

HOVERABLE y los objetivos HUNT, MINE, PLACE, FISH, EAT, CRAFT o FURNACE conservan su implementación previa y no aparecen en las diez tarjetas de esta interfaz.

</details>

<a id="desarrollo"></a>

## 🛠️ Compila tu propia versión

Necesitas **Java 25**. El proyecto incluye **Gradle Wrapper 9.7.1**.

**Windows**

```powershell
.\gradlew.bat build
.\gradlew.bat runClient
```

**Linux / macOS**

```bash
./gradlew build
./gradlew runClient
```

El JAR instalable y el de fuentes se generan en `build/libs/`. `build` compila y ejecuta las pruebas; `runClient` abre un cliente de desarrollo. [GitHub Actions](.github/workflows/build.yml) hace la compilación en cada push.

---

## 👥 Proyecto y licencia

Mantenido en [**Marco035xd/ChatGames-Universal-Helper**](https://github.com/Marco035xd/ChatGames-Universal-Helper). Código y autoría de **Clares**, según [LICENSE](LICENSE).

El código está bajo **MIT**. Los diccionarios ampliados de terceros conservan su atribución **CC BY-SA 4.0** en [WORDLIST_NOTICE.md](WORDLIST_NOTICE.md).

<sub>Estructura del README inspirada en <a href="https://github.com/kefranabg/readme-md-generator">readme-md-generator</a>, de kefranabg. Diseño y contenido adaptados a este proyecto.</sub>

<p align="center"><a href="#inicio"><strong>↑ Volver arriba</strong></a></p>
