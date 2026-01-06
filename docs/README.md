# PROYECTO TDS: GESTIÓN DE GASTOS

Isabel María Salcedo de Vicente || email: imaria.salcedo@um.es || Subgrupo 3.4

Pablo Martínez Rodríguez || email: p.martinezrodriguez1@um.es || Subgrupo 3.3

## Introducción

En este documento presentamos la documentación para el proyecto de la asignatura Tecnologías de Desarrollo Software, en la que hemos desarrollado de principio a fin una aplicación de escritorio programada en Java y JavaFx para gestionar gastos, visualizarlos, filtrarlos, editarlos, etc. Además, da soporte a la importación de gastos con posibilidad de ampliar a futuro a varios formatos; y maneja también la creación de cuentas compartidas para ayudar al usuario a repartir gastos de manera muy sencilla.

A continuación, repasaremos algunos aspectos del proyecto fundamentales para su diseño y estructura, así como una explicación de las decisiones más importantes tomadas durante la realización, y terminaremos con un manual de usuario donde especificaremos el uso de la aplicación para que resulte sencillo e intuitivo.

Para ejecutar la aplicación simplemente desde Eclipse, en el paquete es.um.tds, damos click derecho a "App.java" y le damos a "Run as Java Application"

## Diagrama UML

Diagramas de clases UML sencillo incluyendo clases del modelo y repositorios.

<img src="imagenes/finalUML.png">

## Historias de usuario

**Objetivo 1: gestión de los gastos**

Meta: permite llevar un seguimiento/registro de los gastos que el usuario va introduciendo.
Historias de usuario: 
- Historia 1.1: CLI ->
Como usuario quiero registrar y editar mis gastos mediante el uso de comandos a través de una terminal de comandos.
Criterios de Aceptación: debe acordarse previamente la estructura de los comandos que el usuario debe introducir. 

- Historia 1.2: UI ->
Como usuario quiero registrar y editar mis gastos mediante el uso de una interfaz gráfica que me ayude a visualizar los datos. 
Criterios de Aceptación: tiene que haber cohesión de estilo, usabilidad y tiempo de respuesta acotado para una mayor fluidez.

- Historia 1.3: Editar y crear gastos ->
Como usuario quiero editar gastos antiguos, crear nuevos datos y poder organizarlos por categorías. 
Criterios de Aceptación: se pueden eliminar gastos (y deshacer el cambio), así como editar y crear uno nuevo, asegurándose de que la entrada de datos sea válida. 

**Objetivo 2: Representación gráfica de los datos**

Meta: mostrar los datos del usuario de una forma más clara y visual.
Historias de usuario: 
- Historia 2.1: Tabla y lista ->
Como usuario quiero consultar y visualizar mis gastos mediante el uso de tablas y/o listas.
Criterios de Aceptación: la representación de los datos debe ser clara y legible. 

- Historia 2.2: Diagramas ->
Como usuario quiero consultar y visualizar mis gastos mediante el uso de diagramas de barras y/o circulares.
Criterios de Aceptación: la representación de los datos debe ser clara y legible, teniendo en cuenta los contrastes de los colores elegidos. 

- Historia 2.3: CalendarFX ->
Como usuario quiero consultar y visualizar mis gastos en un formato de calendario.
Criterios de Aceptación: la representación de los datos debe ser clara y legible. 

**Objetivo 3: Filtro de gastos**

Meta: filtrar los gastos del usuario según una lista de parámetros.
Historias de usuario: 

- Historia 3: Filtrado ->
Como usuario quiero filtrar mis gastos por fechas, categorías o combinación a través de un filtrado de gastos para poder tener una visión estructurada de mis gastos.
Criterios de Aceptación: las fechas introducidas y el formato de estas deben ser válidos, si no es  así se informará del error . Si no existen gastos que cumplan los criterios del filtro se mostrará un mensaje indicándolo. Se puede modificar una parte del filtro sin que la otra se reinicie.

**Objetivo 4: Sistema de alertas**

Meta: notificar al usuario si ha sobrepasado algún límite de gasto definido por él.
Historias de usuario: 
- Historia 4.1: Definición de límites
Como usuario quiero definir límites mediante una configuración para tener un control sobre mis gastos.
Criterios de Aceptación: el límite debe ser positivo.

- Historia 4.2: Notificación de alertas
Como usuario quiero ser avisado mediante una notificación para saber si he sobrepasado algún límite con mis gastos.
Criterios de Aceptación: la notificación debe ser breve, concisa y llamativa.

- Historia 4.3: Historial de alertas
Como usuario quiero poder acceder a todas las alertas que me han sido notificadas a través de un historial para visualizarlas en cualquier momento.
Criterios de Aceptación: el historial debe contener todas las alertas

**Objetivo 5: Cuentas compartidas**

Meta: Poder repartir los gastos entre distintos usuarios de manera automática, indicando quien debe y a quién le deben dinero.
Historias de usuario: 
- Historia 5.1: Creación de la cuenta
Como usuario quiero poder definir los usuarios con los que voy a compartir los gastos indicando si fuera necesario los porcentajes que asume cada uno, a través de la opción de creación de cuenta compartida para comenzar a usarla y que automatice la distribución de gastos.
Criterios de Aceptación: debe de tener al menos 2 miembros y debe permitir definir los porcentajes o repartirlos equitativamente por defecto.

- Historia 5.2: Repartición de gastos
Como usuario quiero poder visualizar si debo o me deben dinero tras registrar un gasto en una cuenta compartida mediante la distribución del gasto según los porcentajes definidos para evitar tener que hacer el cálculo manualmente.
Criterios de Aceptación: debe de aparecer el dinero que se debe (con un - delante) o el dinero que le deben (con un +) tras los gastos realizados en la cuenta y se debe actualizar (si es necesario) después de cada gasto que se registre. 

**Objetivo 6: Importación de datos**

Meta: Poder traer datos de una fuente bancaria para registrar los gastos en la app.
Historias de usuario: 
- Historia 6.1: Importación en formato CSV
La aplicación debe permitir importar datos de gasto en formato CSV. Es decir, dado un fichero (de texto plano) con datos de gasto, la aplicación puede leerlo para incorporar los datos de los gastos en la aplicación.
Criterios de Aceptación: debe permitir distintos formatos y ser robusta y tolerante a fallos.

## Diagrama de interacción

Este diagrama de interacción representa la historia de usuario sobre la creación de límites, que es iniciada en la ventana Home dándole al botón, cuyo evento al hacer click es la función "manejadorAddLimite". Esta función recoge los valores de algunos campos, fundamentales para especificar como va a ser el límite creado. Se llama entonces al controlador del modelo, que primero crea el límite llamando a la factoría de límites y luego lo guarda en el repositorio.

<img src="imagenes/diagramaInteraccion.png">

## Arquitectura de la aplicación

La aplicación ha sido diseñada siguiendo el patrón arquitectónico de Modelo-Vista-Controlador. Este nos permite una clara separación de responsabilidades, lo que facilita el mantenimiento y la posible expansión de las utilidades de la aplicación en un futuro.

### Modelo

Esta parte encapsula la lógica y las reglas, así como la gestión de datos. Este es completamente independiente a la interfaz de usuario. Lo conforman las clases Gasto, Categoría, Limite, CuentaCompartida y los importadores. Estas entidades conforman la lógica de negocio y son la base del funcionamiento de la aplicación.

### Vista

Formada por las clases HomeController, ConsolaController, EstadisticasController, EditarGastoController y CuentasCompController. Se encargan de darle funcionalidad a los botones de la interfaz para hacer la aplicación interactiva y que una acción del usuario desemboque en el comportamiento deseado de este. No accede a los objetos de negocio, tan solo llama al controlador invocando al método correspondiente según qué evento haya ocurrido.

### Controlador

Actúa como intermediario entre el modelo y la vista. La clase ControladorDeModelo se asegura de realizar todas las acciones que solicita la vista, no permitiendo que esta manipule los datos directamente, cumpliéndose así el Patrón Experto. 


## Decisiones de diseño

Algunas de las decisiones de diseño más importantes son que a la hora de importar gastos, solo se importarán los gastos cuya categoría ya exista en el sistema, y los gastos pertenecientes a cuentas compartidas serán ignorados a no ser que el pagador sea "Me". Otras decisiones a tener cuenta son que para la realizacion del diseño gráfico del calendario de gastos y para la consola no se ha utilizado ninguna librería adicional. En cuanto al funcionamiento de la consola, hemos decidido no añadir funcionalidad relacionada con las cuentas compartidas ya que considerabamos que los comandos serian complejos y poco intuitivos.

## Patrones de diseño usados

A lo largo del desarrollo de la aplicación han surgido varios problemas que hemos solucionado utilizando los siguientes patrones de diseño.

### Singleton

Utilizado para asegurarnos de existe una única instancia de los componentes centrales, proporcionando un punto de acceso global a ellos.
Usado en: Controlador, Repositorios y Factorias.
Este patrón nos asegura la consistencia de datos en toda la aplicación.

### Repositorio

Para desacoplar la lógica de negocio de la persistencia de datos. Se utiliza una interfaz repositorio padre y una interfaz hija para cada tipo de repositorio. Nos permite cambiar el método de persitencia de JSOn a cualquier otro fácilmente.

### Adaptador

Utilizado en la importación de datos, permitiendonos importar gastos desde ficheros de distintos formatos y también habilitando la extensión a nuevos formatos en el futuro. La clase LectorCSV se encarga de leer los datos del fichero y pasarselos al adaptador que es el que convierte estos en objetos Gasto que son los que maneja nuestro sistema.

### Factoría

Utilizado para los comando, limites y adaptadores de importación. El trabajo de estas es devolver un objeto de la clase adecuada segun lo que se le pida, por ejemplo según el comando que introduce el usuario en la consola.

### Estrategia

Utilizado en la gestión de los limites de gastos. El sistema trata a todos los limites de la misma forma por la interfaz ILimite, pero cada tipo de limite tiene un algoritmo disinto para calcular si ha sido superado. Esto nos permite tambien añadir limites de otro tipo en el futuro haciendo que estos implementen la interfaz ILimite.

### Command

Todas las clases comando implementan la interfaz IComando e implementan el método ejecutar de manera independiente. Esto nos evita tener un switch enorme para cada posible comando del sistema y además, si en el futuro queremos añadir nuevos comandos solo tendríamos que crear la clase correspondiente e implementar el método ejecutar, sin tener que cambiar nada del código ya existente. 



## Manual de usuario

### Ventana Home

Al abrir la aplicación lo primero que veremos será la ventana Home, en esta ventana veremos 4 secciones. La primera, en la parte superior, es común es a todas las ventanas de la aplicación y aqui encontramos los 4 botones para navegar entre cada ventana. A continuación en la parte central tenemos la sección principal, aquí encontramos lo necesario para añadir un gasto Indicando la cantidad, fecha, categoría y descripción de este, rellenando los campos pertinentes y pulsando el botón "Añadir" para confirmar. Además junto al botón de añadir se encuentra el botón "Importar", que nos permitirá elegir un fichero del que importar gastos. Adicionalmente, junto al selector de categoría, tenemos la opción de crear una nueva categoría, escribiendo el nombre de esta y presionando el botón "+" y junto a este, existe la posibilidad de borrar una categoría del sistema, seleccionandola y presionando el botón con el icono de papelera.


<img src="imagenes/Home.png">
 

En la parte dereecha, encontramos el filtro de búsqueda. En esta sección tenemos varias opciones para filtar los gastos existentes. Tenemos unas casillas que podemos marcar para elegir las categorías o meses de los que queremos ver los gastos. Además encontramos dos selectores de fechas, que nos permiten filtrar los gastos registrados entre esas dos fechas. Si pulsamos el boton de "Filtrar". Si presionamos este sin aplicar ningún filtro aparecerán todos los gastos que tengamos registrados.


<img src="imagenes/filtro.png">
 

En la imagen de abajo podemos ver un ejemplo en el que estamos filtrando los gastos que pertenecen a la categoría entretenimiento y se registraron en enero. Si nos fijamos en los resultados podemos observar que para cada gasto aparecen dos botones. "Borrar" que elimina el gasto y "Editar" que nos abrirá una ventana en la que podremos editar cualquier campo del gasto seleccionado.

<img src="imagenes/filtro2.png">
 

 En esta ventana de edición tendremos 4 campos con los valores actuales del gasto seleccionado y se nos dará la opción de modificar cualquiera de ellos. Al presionar el botón "Guardar" se confirmarán los cambios si existen.

<img src="imagenes/editar.png">


Para terminar con la ventan Home, en la parte izquierda encontramos la sección de gestón de limites. Empezando por abajo, aquí es donde crearemos nuestros limites. Podemos elegir si será de tipo mensual o semanal, estipular una cantidad para el límite y opcionalmente, asignarle una categoría a este.

<img src="imagenes/limites.png">

Una vez hayamos creado algún limite, estos aparecerán en el cuadro "Límites creados", aquí, igual que con los gastos, para cada límite aparecerá un botón de borrar que eliminará este del sistema.

<img src="imagenes/lim2.png">

Si superamos la cantidad estipulada por alguno de los límites, bajo las condiciones de este (temporal o de categoria) el sistema lanzará una alerta al usuario avisando de que se ha superado un limite, tras esto, en el apartado "Historia de notificaciones" podremos ver una notificacion por cada limite que se haya superado.


<img src="imagenes/alerta.png">
<img src="imagenes/lim3.png">


### Ventana Estadisticas

La ventana Estadisticas muestra un resumen de los gastos registrados en el sitema en diferentes formatos. A la izquierda encontramos un tabla con todos los gastos y en ella podemos ver todos los campos de cada uno de ellos. En la parte derecha superior se encuentra un gráfico de barras por catergoría. Debajo del gráfico de barras tenemos dos representaciones más, un diagrama circular, que también agrupa la cantidad de los gastos por categoría y un calendario del mes actual, que nos muestra la cantidad de gastos por día con un mapa de calor.

<img src="imagenes/Est3.png">


### Ventana Cuentas Compartidas

En la ventana de cuentas compartidas, en la parte inferior izquierda encontramos la lista de las cuentas compartidas creadas y junto a cada una de ellas dos botones "Borrar" que eliminará la cuenta correspondiente y"Abrir", que nos permitirá visualizar en la parte derecha de la ventana el saldo de todos los integrantes de esta así como añadir un gasto seleccionando una cantidad y un integrante.

Cada vez que se añada un gasto se calcula que cantidad debe/le deben a cada integrante, muy útil para cuando es una persona la que paga en un restaurante, viaje, regalo, etc.

Para crear una cuenta ponemos un nombre en el campo de texto y le asignamos (o no) un porcentaje. Cuando hayamos metido esos datos le damos a "+" y cuando ya hayamos añadido a todos los integrantes le damos a crear cuenta.

Aquí tenemos 2 posibles opciones de creación de la cuenta:
- Podemos asignar a todos los integrantes un porcentaje personalizado e ir viendo el porcentaje restante que queda por asignar a la derecha.
- O bien se puede directamente sólo escribir los nombres de las personas y la propia aplicación hará una asignación de porcentajes igual para todos, es decir si hay 4 integrantes asignará 25% a todos.

<img src="imagenes/CC.png">

<img src="imagenes/CC1.png">

Abajo muestro un ejemplo de una cuenta tras darle al botón "Abrir" y meterle un gasto de 30€ a nombre de Isa:

<img src="imagenes/CC2.png">

En este caso a Isa le deben 21€, por ello su saldo es ese y aparece en verde por ser en positivo, mientras que, Lucas debe 12€, que aparece en rojo y en negativo.

## Ventana Consola 

Si se prefiere utilizar una interfaz similar a la de la consola de cualquier sistema operativo, simplemente hay que acceder a la ventana "Consola" y teclear los comandos correspondientes a lo que se quiera hacer.

Para tener una visión general de la funcionalidad que ofrece la consola debe escribir el comando "ayuda" y se mostrarán en la pantalla todos los comandos y su función, así como sus parámetros.

<img src="imagenes/Cayuda.png">

Aquí muestro un ejemplo de uso de algunos comandos:

<img src="imagenes/consola2.png">

## Conclusiones

Hemos aprendido mucho durante la realización de este proyecto y ambos estamos muy contentos con nuestro trabajo ya que hemos tenido que afrontar varias situaciones complicadas en las diferentes etapas del desarrollo, así como momentos de desacuerdo, confusión sobre cuál era la mejor manera de implementar una funcionalidad, etc. Además, no sólo ha sido un proyecto de mayor tamaño que los anteriores realizados, si no que adicionalmente hemos tenido que aprender a trabajar con herramientas como Scene Builder, JavaFX y sobre todo GitHub, que también nos ha supuesto un reto porque la habíamos usado muy poco antes.

Ha sido muy interesante haber tenido que desarrollar una aplicación tomando decisiones sobre el diseño, implementación, estructura, etc, todo ello partiendo desde un enunciado y dando pie a mucha creatividad y libertad. Por ello, no solo hemos ganado conocimiento sobre los patrones de diseño, programación orientada a objetos y cuestiones técnicas, si no que también hemos ganado en comunicación, capacidad de resolución de problemas e incluso la habilidad de crear una interfaz sencilla, intuitiva y estética de la que estamos muy orgullosos.

Por último, decir que también hemos sido capaces de llevar una buena organización a pesar de haber pasado de ser 3 a 2 miembros, lo que nos ha dado la capacidad de actuar ante un cambio y adaptarnos a él para que el resultado siga siendo de calidad y bien trabajado. Al final este proyecto nos ha llevado unas 30 horas a cada uno y hemos aprovechado cada una de ellas para pulir el producto final y quede conforme al esfuerzo que le hemos dedicado.