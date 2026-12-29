# Java CRUD con interfaces

## Descripción

Proyecto educativo de consola que administra clientes en memoria mediante operaciones CRUD, ordenamiento y paginación. Su objetivo es practicar diseño orientado a objetos sin frameworks ni base de datos. Los datos se pierden al finalizar el programa.

## Conceptos de POO aplicados

- **Encapsulación:** `Cliente` mantiene sus atributos privados y expone constructores, getters y setters.
- **Abstracción:** `CrudRepositorio`, `OrdenableRepositorio` y `PaginableRepositorio` separan los contratos de su implementación.
- **Polimorfismo:** `AppRepositorio` utiliza una referencia `CrudRepositorio<Cliente>` respaldada por `ClienteLisRepositorio`.
- **Implementación de múltiples interfaces:** `ClienteLisRepositorio` reúne las tres capacidades. No hay herencia múltiple entre clases ni interfaces que extiendan otras interfaces en el código actual.
- **Composición y colecciones:** el repositorio almacena objetos `Cliente` en una `List` respaldada por `ArrayList`.
- **Separación de responsabilidades:** el modelo representa los datos, el repositorio los gestiona y la aplicación demuestra su uso.

## Tecnologías y requisitos

- Java y biblioteca estándar: colecciones, expresiones lambda, streams, referencias a métodos, `var` y expresiones `switch` con flechas.
- JDK 21 o posterior (probado en CI con 21 y 23), con `javac` y `java` disponibles en la terminal.
- Maven para la compilación recomendada. `pom.xml` establece Java 21 como versión objetivo y codificación UTF-8.
- CI compila y empaqueta con Maven en Java 21 y 23. No hay Gradle, dependencias externas ni pruebas automatizadas configuradas.

## Compilar y ejecutar

Desde la carpeta raíz del proyecto, después de obtener una copia local:

### Con Maven

```sh
mvn package
java -cp target/classes org.poointerface.AppRepositorio
```

Maven conserva la organización actual de los fuentes en la raíz y genera el paquete JAR en `target`.

### Alternativa con javac

```sh
mkdir -p out
javac --release 21 -encoding UTF-8 -d out AppRepositorio.java modelo/Cliente.java repositorio/*.java
java -cp out org.poointerface.AppRepositorio
```

En PowerShell o CMD, crea `out` con `mkdir out` si no existe y ejecuta los mismos comandos de compilación y ejecución. El parámetro `-d out` genera las carpetas correspondientes al paquete `org.poointerface`, aunque los fuentes estén organizados directamente en la raíz.

La aplicación imprime los clientes iniciales, una selección paginada, el listado ordenado por nombre y la actualización del cliente con identificador 2. La demostración de eliminación está comentada en `AppRepositorio.java`.

## Estructura

```text
AppRepositorio.java                 Punto de entrada y demostración
pom.xml                             Compilación Maven para Java 21
.github/workflows/ci.yml             CI con Java 21 y 23
modelo/
  Cliente.java                      Identificador, nombre y apellido
repositorio/
  CrudRepositorio.java              Crear, listar, buscar, editar y eliminar
  OrdenableRepositorio.java         Listar por campo y dirección
  PaginableRepositorio.java         Listar por intervalo de índices
  ClienteLisRepositorio.java        Implementación en memoria
  Direccion.java                    ASC y DESC
LICENSE                             Licencia MIT
README.md                           Documentación del proyecto
```

## Ejemplos con la API real

Dentro de un método Java, con los imports de `org.poointerface.modelo.Cliente` y `org.poointerface.repositorio.*`:
```java
ClienteLisRepositorio repo = new ClienteLisRepositorio();
Cliente luis = new Cliente("Luis", "Ramos");
repo.crear(luis);
repo.crear(new Cliente("Carlos", "Gomez"));

// Consultar todos y buscar por identificador.
repo.listar().forEach(System.out::println);
Cliente encontrado = repo.porId(luis.getId());
System.out.println(encontrado);

// Ordenar por nombre de forma ascendente.
repo.listar("nombre", Direccion.ASC).forEach(System.out::println);

// Seleccionar los índices 0 y 1: inicio inclusivo, fin exclusivo.
repo.listar(0, 2).forEach(System.out::println);

// Actualizar conservando el identificador original.
Cliente actualizado = new Cliente("Luis", "Pérez");
actualizado.setId(luis.getId());
repo.editar(actualizado);

// Eliminar por identificador.
repo.eliminar(luis.getId());
```

En `AppRepositorio`, las capacidades adicionales se acceden mediante conversiones a `PaginableRepositorio<Cliente>` y `OrdenableRepositorio<Cliente>`, porque la variable está declarada como `CrudRepositorio<Cliente>`.

## Comportamiento y límites actuales

- Los identificadores se generan con un contador estático en `Cliente`.
- `porId` devuelve `null` si no encuentra el cliente; editar o eliminar un identificador inexistente no modifica datos.
- El ordenamiento admite `id`, `nombre` y `apellido`, con `Direccion.ASC` o `Direccion.DESC`, y modifica el orden de la colección interna.
- `listar()` devuelve la lista interna mutable; no es una copia defensiva.
- La paginación recibe índices, no números de página: `listar(1, 3)` devuelve los elementos en las posiciones 1 y 2. Devuelve una copia de ese intervalo.
- La implementación ajusta algunos límites de paginación, pero no valida todos los valores negativos. Usa `0 <= desde <= hasta <= tamaño` para evitar excepciones.
- No hay persistencia, API web, validación completa de entradas ni garantías de uso concurrente.

## Autor y licencia

Kevin Royo. Proyecto distribuido bajo la licencia MIT incluida en `LICENSE`.
