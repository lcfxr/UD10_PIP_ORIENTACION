# UD10_PIP_ORIENTACION
UD10 - Orientación para la prueba práctica
Acceso a bases de datos con JDBC

Contexto de referencia: taller mecánico.

Un taller mecánico necesita una pequeña aplicación Java para gestionar la información de los
vehículos que atiende y de las reparaciones realizadas.
La aplicación deberá permitir trabajar con una base de datos SQLite desde Java, organizando el
código en clases y separando las responsabilidades principales del programa.
Este documento no es un ejercicio para entregar. Su finalidad es ayudarte a comprender el tipo de
aplicación que tendrás que desarrollar en la prueba práctica y los contenidos que deberás saber
aplicar.

Qué tipo de aplicación tendrás que desarrollar.

La prueba práctica consistirá en crear una aplicación Java que gestione información persistente
mediante una base de datos.
En un contexto como el de un taller mecánico, podríamos tener dos tipos principales de información:
• Vehículos registrados en el taller.
• Reparaciones realizadas sobre esos vehículos.
Por ejemplo, un vehículo podría tener datos como:
• Identificador.
• Matrícula.
• Marca.
• Kilómetros.
• Coste acumulado de reparaciones.

Una reparación podría tener datos como:
• Identificador de la reparación.
• Identificador del vehículo.
• Fecha.
• Descripción.
• Coste de la reparación.
La idea importante no es memorizar este contexto concreto, sino comprender la estructura general de la aplicación.

Qué deberás saber hacer:

En la prueba tendrás que demostrar que sabes construir una aplicación Java conectada a una base de datos SQLite.

Para ello, deberás ser capaz de:
• Crear clases del modelo que representen los datos principales de la aplicación.
• Crear una clase de conexión para centralizar el acceso a la base de datos.
• Crear clases de acceso a datos para agrupar las operaciones sobre la base de datos.
• Insertar objetos Java como registros en una tabla.
• Recuperar registros de la base de datos y convertirlos en objetos Java.
• Almacenar varios objetos recuperados en un ArrayList.
• Buscar un registro concreto por su identificador.
• Modificar información ya almacenada.
• Eliminar información de la base de datos.
• Realizar una operación transaccional cuando dos cambios deban ejecutarse como una unidad.

Flujos que debes comprender.

Uno de los objetivos principales de la prueba será comprobar que entiendes los dos sentidos de transformación entre Java y la base de datos.
Por un lado, deberás saber pasar de objetos Java a registros almacenados:
ArrayList<Vehiculo> → objetos Java → base de datos
Esto significa que puedes tener varios objetos en memoria, recorrerlos y guardarlos en una tabla mediante JDBC.
Por otro lado, deberás saber hacer el proceso contrario:
base de datos → ResultSet → objetos Java → ArrayList<Vehiculo>
Esto significa que puedes ejecutar una consulta, recorrer el resultado fila a fila, crear objetos a partir de cada fila y guardarlos en una colección para seguir trabajando con ellos desde Java.

Organización esperada del código.

La aplicación deberá estar organizada en varias clases. En un contexto como el del taller
mecánico, una posible organización sería:
• Una clase para representar un vehículo.
• Una clase para representar una reparación.
• Una clase para gestionar la conexión con la base de datos.
• Una clase DAO para las operaciones relacionadas con los vehículos.
• Una clase DAO para las operaciones relacionadas con las reparaciones.
• Una clase principal que coordine la ejecución del programa.
Lo importante es que el programa no mezcle todas las responsabilidades en el main. La clase principal debe coordinar el funcionamiento, pero las operaciones de acceso a la base de datos deben estar agrupadas en clases específicas.

Operaciones que debes dominar.

En una aplicación de este tipo deberás saber implementar operaciones como las siguientes:
a) Registrar un nuevo vehículo en la base de datos. Por ejemplo, crear un objeto Vehiculo con su identificador, matrícula, marca, kilómetros y coste acumulado, y almacenarlo como un registro en la tabla correspondiente.

b) Otener todos los vehículos registrados y devolverlos como objetos dentro de un ArrayList<Vehiculo>. Esta operación implica consultar la base de datos, recorrer el ResultSet, crear un objeto por cada fila y añadirlo a la colección.

c) Buscar un vehículo por su identificador. Por ejemplo, localizar el vehículo con un id concreto y devolver sus datos si existe, o detectar que no hay ningún vehículo registrado con ese identificador.

d) Actualizar un dato de un vehículo existente. Por ejemplo, modificar los kilómetros de un vehículo después de una revisión o actualizar su coste acumulado de reparaciones.

e) Eliminar un vehículo por su identificador. Por ejemplo, borrar de la base de datos un vehículo que ya no debe gestionarse en el sistema.

f) Registrar una reparación asociada a un vehículo. Por ejemplo, crear una reparación con fecha, descripción y coste, y almacenarla en la tabla de reparaciones.

g) Realizar una operación transaccional cuando dos cambios estén relacionados. Por ejemplo, registrar una nueva reparación y actualizar el coste acumulado del vehículo dentro de la misma operación. Si una parte falla, la base de datos no debería quedar a medias.

En la prueba deberás evitar construir sentencias SQL concatenando directamente valores variables.

Cuando una operación dependa de datos variables, deberás usar sentencias preparadas con marcadores ? y asignar los valores correspondientes antes de ejecutar la operación.
Esto será necesario en operaciones de inserción, búsqueda, actualización, eliminación y registro de operaciones relacionadas.

Uso de ResultSet y ArrayList.

Cuando la aplicación recupere información de la base de datos, no debe limitarse a mostrar filas sueltas sin organización.
Deberás saber recorrer un ResultSet, leer los valores de cada columna, crear objetos Java con esos datos y, cuando haya varios resultados, almacenarlos en un ArrayList.
Este punto es fundamental porque conecta directamente la base de datos con la programación orientada a objetos.

Uso de transacciones.

En la prueba puede aparecer una operación formada por dos cambios relacionados.
En el contexto de un taller mecánico, por ejemplo, podría ser:
• Registrar una reparación realizada a un vehículo.
• Actualizar el coste acumulado de reparaciones de ese mismo vehículo.
Estos dos cambios deberían realizarse como una unidad. Si uno falla, no deberían guardarse cambios parciales.

Por tanto, deberás comprender cuándo tiene sentido usar una transacción y cómo controlar que una operación compuesta se confirme o se deshaga correctamente.

Qué debes repasar antes de la prueba

Antes de realizar la prueba práctica, repasa especialmente:
• La creación de clases del modelo.
• El uso de constructores y métodos de consulta.
• La conexión con una base de datos mediante JDBC.
• El uso de PreparedStatement.
• La diferencia entre executeQuery() y executeUpdate().
• El recorrido de un ResultSet con while(rs.next()).
• La conversión entre filas de una tabla y objetos Java.
• El uso de ArrayList para almacenar objetos.
• La organización del código en clases DAO.
• El control básico de errores con SQLException.
• El uso de transacciones con setAutoCommit(false), commit() y rollback().

Idea final

La prueba no consistirá en resolver ejercicios aislados, sino en integrar lo trabajado en la unidad dentro de una pequeña aplicación completa. No se trata de memorizar un contexto concreto, sino de entender el flujo general: objeto Java → base de datos base de datos → objeto Java
Y de organizar correctamente el código para que la aplicación pueda almacenar, recuperar, modificar y eliminar información persistente de forma clara y segura.