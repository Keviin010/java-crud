# CRUD de clientes en Java

Hice este ejercicio para practicar interfaces y el manejo de listas en Java. Es un CRUD de clientes por consola: los datos se guardan en memoria y se pierden al cerrar el programa.

## Qué hace

`Cliente` tiene un id, un nombre y un apellido. `ClienteLisRepositorio` guarda los clientes en un `ArrayList` e implementa tres interfaces:
- `CrudRepositorio`: crear, listar, buscar por id, editar y eliminar clientes.
- `OrdenableRepositorio`: ordenar por `id`, `nombre` o `apellido`, con `Direccion.ASC` o `Direccion.DESC`.
- `PaginableRepositorio`: obtener un tramo de la lista con `listar(desde, hasta)`. El índice inicial se incluye y el final no.

`AppRepositorio` crea cuatro clientes y muestra cómo listarlos, obtener un tramo, ordenarlos por nombre y editar uno. El ejemplo de eliminación está comentado.

## Estructura

```text
java-crud/
├── AppRepositorio.java
├── modelo/
│   └── Cliente.java
├── repositorio/
│   ├── ClienteLisRepositorio.java
│   ├── CrudRepositorio.java
│   ├── Direccion.java
│   ├── OrdenableRepositorio.java
│   └── PaginableRepositorio.java
├── README.md
└── LICENSE
```

## Cómo ejecutarlo

Necesitas un JDK 8 o posterior. Desde la carpeta raíz del proyecto, compila y ejecuta:

```sh
javac -d out AppRepositorio.java modelo/*.java repositorio/*.java
java -cp out org.poointerface.AppRepositorio
```

La opción `-d out` deja las clases compiladas en la carpeta `out`, respetando el paquete `org.poointerface`. Los resultados se muestran en la consola; no hay menú ni base de datos.

## Ejemplo

<img width="1028" height="270" alt="p1" src="https://github.com/user-attachments/assets/e71f8552-3245-41a4-8bb8-8e865a33b659" />

## Licencia

Licencia MIT. Consulta [LICENSE](LICENSE).

## Autor

Kevin Royo
