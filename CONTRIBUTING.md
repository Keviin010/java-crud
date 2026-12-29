# Guía de contribución

Gracias por ayudar a mejorar este proyecto educativo de CRUD en Java.

## Antes de empezar

- Revisa README.md para conocer la estructura, el comportamiento y las limitaciones actuales.
- Para errores y propuestas, utiliza las plantillas de incidencias del repositorio.
- Mantén los cambios pequeños y centrados en un único objetivo.
- No incluyas datos personales, secretos, archivos compilados ni configuraciones locales del IDE.

## Preparar el entorno

Se necesita un JDK 8 o posterior y los comandos `javac` y `java` disponibles. No hay Maven ni Gradle configurados ni una versión de Java fijada por el proyecto.

Desde la raíz, compila y ejecuta:
```sh
mkdir -p out
javac -encoding UTF-8 -d out AppRepositorio.java modelo/Cliente.java repositorio/*.java
java -cp out org.poointerface.AppRepositorio
```

En PowerShell o CMD, crea `out` con `mkdir out` si no existe y ejecuta los mismos comandos de compilación y ejecución.

## Ramas

Parte de una copia actualizada de `main`. Usa nombres breves en minúsculas, con guiones para separar palabras y uno de estos prefijos:

- `feature/`: funcionalidades, por ejemplo `feature/busqueda-clientes`.
- `fix/`: correcciones, por ejemplo `fix/validar-paginacion`.
- `docs/`: documentación, por ejemplo `docs/ejemplos-crud`.
- `ci/`: automatización, por ejemplo `ci/compilacion-java`.
- `chore/`: mantenimiento, por ejemplo `chore/plantillas-github`.

## Commits convencionales

Usa el formato `tipo(alcance opcional): descripción breve`.

Tipos recomendados: `feat`, `fix`, `docs`, `refactor`, `test`, `ci` y `chore`.

Ejemplos:

```text
feat(repositorio): añadir búsqueda por apellido
fix(paginacion): validar los límites del intervalo
docs: aclarar la compilación manual
chore: actualizar las plantillas de colaboración
```

Explica en el cuerpo el motivo de los cambios cuando no resulte evidente. Identifica los cambios incompatibles con `!` después del tipo o con un pie `BREAKING CHANGE:`.

## Estilo y comprobaciones

- Conserva los paquetes existentes y la separación entre modelo, contratos e implementación.
- Prioriza nombres claros, encapsulación y métodos con una responsabilidad concreta.
- Evita dependencias nuevas salvo que estén justificadas.
- Compila y ejecuta la aplicación después de modificar código Java.
- Comprueba crear, listar, buscar, editar y eliminar clientes cuando el cambio afecte al CRUD.
- Revisa identificadores inexistentes, orden ascendente y descendente, y límites de paginación cuando corresponda.
- Documenta las comprobaciones y sus resultados reales; no marques como ejecutadas pruebas que no hayas realizado.

Actualmente no hay un sistema de compilación ni una suite de pruebas automatizadas configurados. Añade pruebas reproducibles para las correcciones y funcionalidades cuando sea posible.

## Abrir un pull request

1. Envía tu rama con commits claros.
2. Abre un pull request hacia `main` y completa la plantilla en español.
3. Describe qué cambia, por qué, cómo se ha comprobado y cualquier limitación o incompatibilidad.
4. Actualiza la documentación si cambia el uso o el comportamiento.
5. Atiende los comentarios de revisión y mantén el alcance del cambio.

Participa con respeto y centra los comentarios en el código y en las mejoras propuestas. Las contribuciones se distribuyen bajo la licencia MIT incluida en LICENSE.
