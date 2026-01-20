# Actividad 3 — Configuración de un Entorno de Desarrollo Integrado (IDE)

**Alumno:** Arce Martinez Silvana
**Grupo:** 2DSM-G3
**Fecha:** 19-01-26
**Unidad:** Primera

---

## 1. IDE seleccionado

* **IDE:** Visual Studio Code (VS Code)
* **Versión:** 1.86.x
* **Sistema operativo:** Windows 10/11

---

## 2. Justificación

Se eligió **Visual Studio Code** con base en los siguientes criterios:

* **Ligero y multiplataforma:** Funciona correctamente en Windows, Linux y macOS, con bajo consumo de recursos.
* **Alta extensibilidad:** Cuenta con una gran cantidad de extensiones para distintos lenguajes y herramientas (Git, GitHub, Python, C/C++, etc.).
* **Integración con Git y GitHub:** Permite el control de versiones directamente desde el IDE, facilitando el trabajo colaborativo y el respaldo de proyectos.

---

## 3. Requisitos previos

* **Sistema operativo:** Windows 10 o superior.
* **Conexión a internet:** Para descargar el IDE, extensiones y clonar/subir repositorios.
* **Cuenta de GitHub:** Necesaria para crear y subir el repositorio remoto.
* **Permisos:** Acceso de administrador para instalar software.

---

## 4. Instalación (paso a paso)

1. Acceder al sitio oficial de Visual Studio Code.
2. Descargar el instalador para Windows.
3. Ejecutar el archivo `.exe` descargado.
4. Aceptar los términos y condiciones.
5. Seleccionar opciones recomendadas (agregar VS Code al PATH y crear accesos).
6. Finalizar la instalación y abrir VS Code.

### 4.1 Verificación

* **¿Cómo comprobé que funciona?**
  Se abrió Visual Studio Code correctamente y se creó un archivo de prueba sin errores.
* **Evidencia:** Apertura del editor y creación de un archivo `README.md`.

---

## 5. Configuración inicial

### 5.1 Ajustes básicos

* Activación de **Auto Save** para guardar cambios automáticamente.
* Configuración del tema visual (Dark Theme) para mejor legibilidad.
* Activación del formato automático al guardar archivos.

### 5.2 Extensiones / plugins

| Extensión/Plugin     | Función                        | Por qué                                       |
| -------------------- | ------------------------------ | --------------------------------------------- |
| GitLens              | Mejora el control de versiones | Facilita ver cambios y autores en Git         |
| Markdown All in One  | Soporte para Markdown          | Permite editar y previsualizar archivos `.md` |
| GitHub Pull Requests | Integración con GitHub         | Facilita subir y gestionar repositorios       |

### 5.3 Herramientas adicionales

* **Herramienta:** Git
* **Prueba:** Uso de comandos `git init` y `git status` desde la terminal integrada.

---

## 6. Control de versiones con Git y GitHub

### 6.1 Configuración inicial de Git

```bash
git config --global user.name "Silvana Arce"
git config --global user.email "silvanaarceg3@gmail.com"
```

### 6.2 Creación del repositorio local

```bash
git init
```

### 6.3 Agregar archivos al stage

```bash
git add .
```

### 6.4 Creación del commit

```bash
git commit -m " A3_ReporteIDE_ArceMartinezSilvana.md"
```

### 6.5 Creación del repositorio en GitHub

1. Acceder a GitHub.
2. Crear un nuevo repositorio.
3. Agregar nombre al repositorio
4. Agregar descripción al repositorio
5. Crear repositorio
6. Copiar la URL del repositorio.

### 6.6 Subir el proyecto a GitHub

```bash
git branch -M main
git remote add origin URL_DEL_REPOSITORIO
git push -u origin main
```

---

## 7. Prueba final (mini-ejercicio)

Archivo README.md creado y editado.
git add .
git commit -m "Primer commit"
git push origin main
Repositorio sincronizado correctamente.



## 8. Conclusiones

* Visual Studio Code es un IDE flexible y eficiente para proyectos académicos y profesionales.
* La integración con Git y GitHub permite un control de versiones claro y organizado.
* Documentar la instalación y configuración facilita la reproducción del entorno de trabajo.
