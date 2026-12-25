# 1.4.12 — Diez preguntas nuevas y operaciones con resto

- Amplía el banco de Trivia de 161 a 171 preguntas. Las nuevas respuestas confirmadas son Cobalto, Europa, Alt F4, O, Uno, Transcripción, Hexágono, Amperio, 15 y Rabat.
- Reconoce la etiqueta «(resto)» en las operaciones con `%`. El reto `(6 × 8) % 3 (resto)` se resuelve como `0`.
- Reproduce las 20 rondas completas de los seis registros del 17 al 24 de diciembre de 2026. Incluye 12 de Trivia y 8 de Matemáticas, con una respuesta revelada al agotarse el tiempo.

# 1.4.11 — Cinco preguntas nuevas de diciembre

- Añade cinco respuestas confirmadas: 60, Próxima Centauri, Buenos Aires, 32 y 111. El banco pasa de 156 a 161 preguntas.
- Revisa las 15 entradas del ZIP de registros del 7 al 17 de diciembre. Las 12 rondas posteriores al 11 incluyen 6 de Trivia y 6 de Matemáticas. Pasaporte ya estaba incluido.
- 154 pruebas JUnit aprobadas. Conserva los niveles anunciados, las preferencias, los perfiles y las respuestas personales. JAR preparado en el proyecto sin modificar la instancia de Minecraft.

# 1.4.10 — Doce preguntas de los registros de diciembre

- Añade 12 preguntas distintas con respuestas confirmadas: Decágono, Mitosis, Decamerón, Este, Himalaya, 6, 28, Newton, Glóbulos rojos, MAC, 2 y Roma. El banco pasa de 144 a 156 preguntas.
- Revisa los nueve logs del 7 al 11 de diciembre: 31 rondas completas, 15 de Trivia y 16 de Matemáticas. Deduplica una pregunta nueva repetida y conserva otras dos que ya estaban incluidas.
- Reproduce los niveles Fácil, Normal y Experto del servidor, incluidas las operaciones cortas marcadas como Experto; mantiene los tiempos elegidos por el usuario.
- 151 pruebas JUnit aprobadas, con detección, respuestas, deduplicación, cierre de ronda y conservación de configuraciones, perfiles y archivos personales.
- JAR 1.4.10 preparado localmente. No sustituye la 1.4.9 instalada; el código se publica en GitHub.

# 1.4.9 — Interruptor GG / a en la GUI

- Añade el botón «GG / a: sí/no» en Inicio, junto al tiempo general. Su estado se destaca cuando está activado.
- Usa el mismo ajuste y servicio que `/cgedit roundchat on/off/status`; guarda al pulsar y cancela el mensaje pendiente al desactivarlo, conservando las respuestas a los minijuegos.
- Mantiene los controles dentro de las dos filas existentes para conservar el espacio de las ventanas pequeñas. Si falla el guardado, conserva el estado anterior y muestra un aviso.
- 148 pruebas JUnit aprobadas, con las comprobaciones existentes de persistencia, perfiles y cancelación de mensajes. Instalado localmente por petición expresa del usuario, reemplazando la 1.4.8 y verificando el SHA-256; se conservan los demás mods y la configuración.

# 1.4.8 — Once preguntas del 28 de noviembre

- Añade 11 preguntas con respuestas confirmadas: 1080, Na, Pasaporte, Mitosis, 1024, Bogotá, 54, Transcripción, Espacio, William Shakespeare y Tesla. El banco llega a 144 preguntas.
- Revisa 28 rondas en los tres archivos: 14 de Trivia y 14 de Matemáticas. Tres rondas de Trivia ya estaban incorporadas y no se duplican.
- Reconoce «Terminó el tiempo. Respuesta: …» como cierre sin ganador, recupera la respuesta revelada, cancela pendientes y programa `a` cuando corresponde.
- Conserva los tiempos, perfiles, bienvenida, enlaces, GG / a y respuestas personales. 148 pruebas JUnit aprobadas.
- JAR preparado dentro del proyecto; no sustituye la versión 1.4.7 instalada.

# 1.4.7 — En preparación local: enlace más corto

- La bienvenida muestra `github.com/Marco035xd/ChatGames-Universal-Helper`, sin el prefijo `https://`. El destino pulsable conserva HTTPS.
- Se mantienen los colores, «Abrir menú» pulsable, el resto de funciones y las 133 preguntas. 144 pruebas JUnit aprobadas.
- JAR preparado dentro del proyecto, sin sustituir la versión instalada.

# 1.4.6 — En preparación local: enlaces de bienvenida

- Muestra la dirección completa del repositorio después de «GitHub:», en turquesa, subrayada y pulsable.
- «Abrir menú» es pulsable y utiliza el comando local `/cgedit gui`, con la misma apertura diferida que la tecla G. No envía mensajes ni comandos al servidor.
- Conserva el diseño, los colores y la bienvenida privada una vez por conexión. La dirección se ajusta al ancho del chat.
- 144 pruebas JUnit aprobadas, incluida la ejecución del comando del enlace sobre el manejador local del menú.
- JAR preparado en el proyecto; no se sustituye la versión 1.4.5 instalada.

# 1.4.5 — Bienvenida personalizada

- Bienvenida privada al entrar a un mundo o servidor con el diseño proporcionado: «INFECTION» blanco y «SERVER» rojo oscuro, ambos en negrita; agradecimiento blanco; autor amarillo y Marco035xd rojo claro.
- Cinco líneas con la sangría solicitada. GitHub gris y pulsable, con la dirección del repositorio al pasar el cursor. Atajos turquesa, «Abrir menú» rojo oscuro y «Pausar» amarillo.
- Se muestra una vez por conexión cuando el mundo ya está disponible. No se repite al reaparecer ni cambiar de dimensión, y se cancela si se abandona la conexión antes de mostrarla. Funciona también con las respuestas pausadas.
- La bienvenida no se envía al servidor ni inicia retos o altera el contador. 143 pruebas JUnit aprobadas, incluidas las de entrada, reconexión, enlace y aislamiento de los detectores.
- JAR preparado localmente y posteriormente instalado por petición expresa del usuario. No se ha publicado todavía.

# 1.4.4 — Mensajes al finalizar

- Envía `GG` tras una victoria confirmada del jugador conectado y `a` si gana otro jugador o el servidor anuncia que se agotó el tiempo sin ganador, aunque se haya intentado responder.
- Espera aleatoria de 1.5 a 2 segundos desde el resultado. Un único mensaje por ronda, con deduplicación entre chat, log y anuncios de premios. Los mensajes no cuentan como respuestas nuevas en las estadísticas.
- Usa el nombre real del jugador conectado; no requiere configurar el nombre ni confunde otro nombre que comparta un prefijo.
- Cancela los mensajes pendientes al pausar, desactivar el juego o la función, cargar un perfil, desconectarse, cerrar el cliente o detectar una nueva ronda. No envía mensajes desde simulaciones ni resultados antiguos sin un reto activo.
- Comandos `/cgedit roundchat on/off/status`, ayuda y persistencia. Los perfiles nuevos incluyen el interruptor; los anteriores conservan el ajuste actual.
- 139 pruebas JUnit aprobadas, incluidas 19 comprobaciones nuevas de resultados, espera real, pérdidas tras responder, ausencia de respuesta, deduplicación, cancelación, perfiles y fallos de guardado o envío.
- JAR preparado localmente y posteriormente instalado por petición expresa del usuario. No se ha publicado esta versión todavía.

# 1.4.3 — Ocho preguntas del segundo registro del 26 de noviembre

- Añade ocho preguntas con respuestas confirmadas: mezcla azul y amarilla → Verde; ángulos de un dodecágono → 1800; capital de Brasil → Brasilia; capital de Ecuador → Quito; ángulos de un cuadrilátero → 360; satélite de la Tierra → Luna; lado opuesto al ángulo recto → Hipotenusa; figura equidistante del centro → Circunferencia. El banco llega a 133 preguntas.
- Revisa 16 rondas completas: 11 de Trivia y 5 de Matemáticas. Tres preguntas de Trivia ya estaban incorporadas y no se duplican. Los cinco problemas matemáticos coinciden con el motor existente.
- Conserva tiempos por categoría y nivel, perfiles, juegos pausados, contador y respuestas personales. No cambia la revisión de configuración ni los solucionadores.
- Reutiliza las pruebas de integración para las tres muestras de registros recientes; 120 pruebas JUnit aprobadas.

# 1.4.2 — Cuatro preguntas de los registros del 25 y 26 de noviembre

- Añade cuatro preguntas con respuestas confirmadas: ruedas de una bicicleta común → 2; continente del Danubio → Europa; animal con rayas blancas y negras → Cebra; piedra con tres escrituras → Piedra de Rosetta. El banco incluido llega a 125 preguntas.
- Revisa siete rondas completas en `2026-11-25-2.log.gz` y `2026-11-26-1.log.gz`: cuatro de Trivia y tres de Matemáticas. Los problemas matemáticos se resuelven con el motor existente.
- Conserva tiempos por categoría y nivel, perfiles, juegos pausados, contador y respuestas personales. No cambia la revisión de configuración ni los solucionadores.
- Reutiliza las pruebas de integración de los registros recientes para ambas muestras; 117 pruebas JUnit aprobadas.

# 1.4.1 — Doce preguntas de los nuevos registros

- Añade 12 preguntas de trivia con respuestas anunciadas por el servidor: Tritón, Merge sort, 6, Hercio, Ribosoma, Dijkstra, Raqueta, 7, Antoine de Saint-Exupéry, H2O, Júpiter y Oro. El banco incluido llega a 121 preguntas.
- Revisa 23 rondas completas de los logs `2026-11-24-2.log.gz` y `2026-11-24-3.log.gz`: 12 de Trivia y 11 de Matemáticas. Los once problemas matemáticos se resuelven con el motor existente.
- Excluye el resultado «Plata» porque no tiene una pregunta visible en los archivos; no se crean asociaciones supuestas.
- Conserva tiempos por categoría y nivel, juegos pausados, perfiles, contador y respuestas personales. No cambia la revisión de configuración ni los solucionadores.
- 114 pruebas JUnit aprobadas: nuevas rondas, respuestas exactas, conservación de ajustes y archivos, prioridad de datos personales, deduplicación de chat/log y cancelación al finalizar.

# 1.4.0 — ChatGames Infection Server y tiempos por dificultad

- Nuevo nombre visible: **ChatGames Infection Server**, en el panel, controles, ayuda, metadatos y README. El JAR se llama `chatgames-infection-server-1.4.0.jar`; se conserva el identificador interno y la configuración existente.
- Cada una de las diez categorías tiene un editor de **Tiempo base**, **Fácil**, **Media (Normal)** y **Difícil (Experto)**. Cada nivel admite tiempo fijo, intervalo aleatorio decimal o heredar su base.
- Selección por la dificultad anunciada por el servidor. La prioridad es nivel propio → base de la categoría → general. Los retos sin nivel anunciado usan la base.
- Comandos y autocompletado por nivel: `/cgedit settime math expert random 20s 30s`, consultas y `default` independiente. Se mantiene la sintaxis anterior y se aceptan alias españoles.
- Perfiles y deshacer incluyen los nuevos intervalos; los perfiles anteriores siguen usando sus tiempos base. Los fallos de guardado restauran los intervalos anteriores.
- Los tiempos anteriores, juegos pausados, contador, respuestas y preferencias personales se conservan. Abrir o cancelar un editor no aplica cambios. Los envíos ya programados mantienen su primer intervalo.
- No se añade espera de agrupación: el intervalo sigue contando desde recibir el reto completo, incluyendo cola y cálculo local.
- 111 pruebas JUnit aprobadas. Verificación visual en Minecraft 26.2 de guardado decimal, cancelación y niveles independientes de Matemáticas y Trivia.

# 1.3.2 — Trivia del 24 de noviembre y logo

- Añade tres preguntas confirmadas por el servidor: Tratado de Tordesillas → 1494; metal líquido → Mercurio; transporte fiable y ordenado → TCP.
- Revisa 14 rondas en los dos logs: 10 ya incorporadas y 4 del día 24. Los tipos observados siguen siendo Matemáticas y Trivia.
- Incorpora el logo de Infection proporcionado por el usuario a la cabecera del README y actualiza la descarga destacada.
- Conserva tiempos, juegos pausados, contador, perfiles y respuestas personales.
- 103 pruebas JUnit aprobadas, incluidas las rondas recientes, disponibilidad en instalaciones existentes y deduplicación de chat/log.

# 1.3.1 — Nuevo formato de ChatGames

- Reconoce Fácil, Normal y Experto; muestra el nivel en el HUD, historial y comandos de diagnóstico.
- Extrae las operaciones completas del anuncio, con varios grupos de paréntesis. Evita responder con un fragmento de una operación incompleta o inválida.
- Reconoce «Jugador respondió … en … s.» y «Recibió los premios de …»: cierre, cancelación, aprendizaje y contador tras el resultado.
- Añade 4 preguntas de trivia, 5 anagramas exactos, 4 patrones para completar palabras y 1 palabra canónica confirmados en los logs.
- Conserva el formato anterior, tiempos decimales, estados, perfiles y respuestas personales.
- 100 pruebas JUnit aprobadas; reproducción local del reto Experto con respuesta 589, dificultad y cierre de ronda verificados en Minecraft 26.2.

# 1.3.0 — Centro de control

- Panel con cinco pestañas: Inicio, Juegos, Historial, Perfiles y Pruebas.
- Tema uniforme, pestaña seleccionada resaltada, búsqueda sin tildes y filtros por estado.
- Historial temporal de 100 retos: espera elegida, tiempo de primer envío, fuente, resultado observado y resumen. No atribuye victorias.
- Hasta 32 perfiles con vista previa, carga, confirmación de borrado y deshacer persistente; excluyen IA, rutas de logs y datos aprendidos.
- Laboratorio local con ejemplos y resultados asíncronos; no envía chat ni consulta IA.
- H para pausar/reanudar, reasignable; se mantiene G.
- Comandos profile, history, report, hud, pause y resume, autocompletado de perfiles y cuarta página de ayuda con comandos pulsables.
- HUD del reto renovado con estado en español y barra de espera; respeta F1 y las pantallas abiertas.
- Escritura por sustitución de config/perfiles y restauración en memoria ante fallos de carga.
- El lector de logs espera a que termine su hilo al cerrar, evitando bloqueos intermitentes del archivo en Windows.
- 93 pruebas automatizadas y revisión funcional en Minecraft 26.2 con un mundo local de desarrollo.

# Cambios

## 1.2.5

- Panel superior permanente con «Nuevo minijuego en MM:SS», activable desde Contador y con alternativa de mostrar solo los últimos 10 segundos.
- El panel distingue el reto en curso y la espera posterior al resultado. La respuesta no reinicia un intervalo completo: se descuenta lo ya transcurrido desde el inicio.
- Intervalo configurable por minutos y segundos; valor inicial 08:01 basado en 176 intervalos medidos en los registros de noviembre (entre 08:00 y 08:03).
- El antiguo intervalo predeterminado de 25 minutos se migra a 08:01; se conservan los demás intervalos personalizados y los controles de activación, sonido y volumen.
- Comandos `countdown interval 8 1` y `countdown view full/last10`. Se mantienen el aviso musical final, la sincronización con retos reales y el reinicio al desconectarse.
- Informe de horas y referencias en `ANALISIS_INTERVALOS_2026_11_ES.md`, con corpus de regresión sin conversaciones de jugadores.

## 1.2.4

- Eliminada la espera de 350 ms de silencio o hasta 3 segundos para agrupar el chat: los retos completos se procesan al llegar.
- Lectura directa de los retos desde el chat en vivo; el archivo de registro queda como respaldo con deduplicación.
- El intervalo de cada juego se cuenta desde la recepción del reto completo e incluye el tiempo de cola y cálculo local. Si ese tiempo ya transcurrió, se envía en cuanto la respuesta está lista.
- Las preguntas partidas y las ecuaciones conservan sus líneas hasta disponer del texto necesario, sin temporizador de espera después de completarlas.
- Los mensajes de jugadores no se añaden a los retos. Se mantienen los controles de pausa y cancelación y los ajustes guardados.

## 1.2.3

- Botones −0.1 y +0.1 segundos para ajustar el tiempo fijo o los límites mínimo y máximo de cada minijuego.
- Opción rápida de intervalo aleatorio de 2.1 a 2.9 segundos y ejemplos visibles de decimales con punto o coma.
- Los comandos de tiempo aceptan coma decimal además de punto, con sugerencias para intervalos decimales.
- Los tiempos propios se guardan con precisión de milisegundos y se conservan al reiniciar.

## 1.2.2

- Acceso rápido al menú privado con la tecla G, configurable en los controles de Minecraft bajo la categoría ChatGames.
- El acceso utiliza la misma interfaz de `/cgedit gui` y funciona con las respuestas automáticas en pausa.
- El atajo solo abre el menú durante el juego y descarta las pulsaciones recibidas mientras otra pantalla está abierta.
- Traducciones del control al español y al inglés.

## 1.2.1

- Revisión de 70 registros de ChatGames del 2 al 20 de octubre de 2026, con 328 rondas confirmadas por resultados del servidor.
- Incorporación de 15 preguntas de trivia, 57 máscaras para completar palabras, 52 anagramas concretos y 19 palabras del vocabulario del servidor.
- Consulta de los anagramas incluidos y del vocabulario canónico al actualizar instalaciones existentes, conservando la prioridad de los datos personales y aprendidos.
- Corpus de regresión con referencias a los registros originales y análisis en `ANALISIS_LOGS_2026_10_ES.md`.

## 1.2.0

- Migración a Minecraft Java 26.2, Fabric Loader 0.19.5, Fabric API 0.161.0+26.2 y Java 25.
- Actualización de pantallas, widgets, componentes de chat, HUD y envío de respuestas a las APIs de 26.2.
- Aviso de próximo minijuego durante los últimos 10 segundos, con una nota privada por número.
- Intervalo inicial de 25 minutos, configurable; sincronización por retos reales, anuncios reconocidos y ajuste manual.
- Reinicio de la referencia al desconectarse; las estimaciones vencidas no inventan nuevas rondas.
- GUI del contador con activación, sonido, volumen, intervalo, guardado y cancelación.
- Vista previa de diez segundos con un reloj independiente del evento real.
- Lectura de mensajes con saltos de línea escapados y del formato de log de desarrollo de 26.2.
- Conservación de los tiempos de respuesta y preferencias de 1.1.0; las bases de palabras y trivia permanecen iguales.

## 1.1.0

- Interfaz privada con tarjetas, información al pasar el cursor, controles por juego y editor de intervalos.
- Ayuda, autocompletado, controles de HUD y avisos, persistencia y documentación para GitHub.

## 1.0.9

- Intervalo inicial de respuestas de 0 a 1 segundo y soporte de 0 segundos sin espera añadida.
