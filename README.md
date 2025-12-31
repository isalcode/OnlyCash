# PROYECTO TDS: GESTIÓN DE GASTOS

Isabel María Salcedo de Vicente || email: imaria.salcedo@um.es

Pablo Martínez Rodríguez || email: pablomartinezrodriguez1@um.es

## Introducción


## Diagrama UML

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
- Historia 6.1: Importación en formato JSON
La aplicación debe permitir importar datos de gasto en formato json. Es decir, dado un fichero (de texto plano) con datos de gasto, la aplicación puede leerlo para incorporar los datos de los gastos en la aplicación.
Criterios de Aceptación: debe permitir distintos formatos y ser robusta y tolerante a fallos.

- Historia 6.2: Importación en formato XML
La aplicación debe permitir importar datos de gasto en formato XML. Es decir, dado un fichero (de texto plano) con datos de gasto, la aplicación puede leerlo para incorporar los datos de los gastos en la aplicación.
Criterios de Aceptación: debe permitir distintos formatos y ser robusta y tolerante a fallos.

## Diagrama de interacción

