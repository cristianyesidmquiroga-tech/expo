# Reglas del repositorio

Aplicación de escritorio en Java Swing, hecha en NetBeans como trabajo de formación del SENA (ADSO). Calcula el salario de un trabajador (valor hora, auxilio de transporte, horas extra diurnas, nocturnas y festivas) y lleva una tabla de empleados con conteo de mujeres y hombres.

## Comandos

- No hay pruebas automáticas; se prueba a mano: abrir el proyecto Maven en NetBeans y correr `src/main/java/salario/salario.java` (clic derecho > Run File).
- Entregar: `node ~/repos/herramientas/skills/git/entregar.js "tipo: descripción"`.

## Reglas

- Todo en español: commits, PR, issues y textos de la ventana.
- Una funcionalidad por rama y por PR, con su issue; commits `tipo: descripción`.
- Nada de force, reset --hard, amend ni rebase sobre lo publicado; se corrige con `git revert`.
- Sin atribución a herramientas de IA en commits, PRs ni archivos. `CLAUDE.md` y `.claude/` nunca se suben.
- Archivos de código de máximo 700 líneas y casi sin comentarios.
- El `.env` real no se sube.
- Se construye lo que pide la guía, con la estructura de carpetas y los nombres que enseña, sin agregar funcionalidades que la guía no pide.
- El código modelo de la guía solo sirve de referencia; nunca se copia.
- Comentarios y textos mínimos, con redacción natural.
- La ventana se diseña con el editor visual de NetBeans: `initComponents()` y `salario.form` no se editan a mano. La lógica va en los métodos de cada botón.

## Estructura

- `pom.xml`: proyecto Maven de NetBeans.
- `src/main/java/salario/salario.java`: ventana (`JFrame`) con los datos del trabajador, el cálculo salarial y los botones Calcular, Agregar y Eliminar Todo.
- `src/main/java/salario/salario.form`: diseño de la ventana que usa el editor visual de NetBeans.
