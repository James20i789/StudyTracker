<div align="center">

# 🧳 Sistema de Gestión de Paquetes Turísticos

**Aplicación de consola en Java para administrar clientes, paquetes turísticos y ventas.**

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk&logoColor=white)
![NetBeans](https://img.shields.io/badge/IDE-NetBeans%2021-1B6AC6?logo=apachenetbeanside&logoColor=white)
![Tipo](https://img.shields.io/badge/tipo-aplicaci%C3%B3n%20de%20consola-blue)
![Estado](https://img.shields.io/badge/estado-en%20desarrollo-yellow)

</div>

---

## 📖 Descripción

Este proyecto es un sistema orientado a objetos, desarrollado en **Java** y ejecutado por consola, que permite gestionar el ciclo básico de una agencia de turismo: registrar **clientes**, administrar **paquetes turísticos** y procesar **ventas** con su detalle.

Está organizado en tres capas (`Model`, `UTIL` y `VISTACONTROL`) para separar los datos, las herramientas de apoyo y la interacción con el usuario, lo que facilita el mantenimiento y la ampliación del código.

## ✨ Características

- 👤 **Gestión de clientes**: registro y administración de los datos de cada cliente.
- 🏝️ **Gestión de paquetes turísticos**: alta y control de los paquetes ofrecidos.
- 🧾 **Gestión de ventas**: registro de ventas con su detalle (`Venta` y `DetalleVenta`).
- 🗂️ **Repositorios**: acceso a los datos desacoplado mediante una clase base (`RepositorioBase`) y repositorios específicos por entidad.
- ✅ **Validación de datos**: comprobación de las entradas del usuario con la clase `Validador`.
- ⌨️ **Lectura segura por consola**: métodos como `enteroEnRango` y `decimal` en `Lectura` para evitar entradas inválidas.
- 🔐 **Módulo de seguridad** y 💾 **persistencia de datos** en las clases `Seguridad` y `Persistencia`.
- 🧮 **Menú de utilidades**: números pares, cuenta regresiva y cálculo de promedio.

## 🏗️ Arquitectura

```mermaid
flowchart LR
    V["VISTACONTROL<br/>Menús y controladores"] --> M["Model<br/>Entidades y repositorios"]
    V --> U["UTIL<br/>Lectura, validación y apoyo"]
```

| Paquete | Responsabilidad |
|---|---|
| `Model` | Entidades del negocio (`Cliente`, `PaqueteTuristico`, `Venta`, `DetalleVenta`) y repositorios que gestionan sus datos. |
| `UTIL` | Herramientas reutilizables: lectura por consola, validaciones, seguridad, persistencia y procesos auxiliares. |
| `VISTACONTROL` | Punto de entrada, menús y controladores que conectan al usuario con el modelo. |

## 📁 Estructura del proyecto

```
src/
├── Model/
│   ├── Cliente.java
│   ├── PaqueteTuristico.java
│   ├── Venta.java
│   ├── DetalleVenta.java
│   ├── RepositorioBase.java
│   ├── RepositorioClientes.java
│   ├── RepositorioPaquetes.java
│   └── RepositorioVentas.java
├── UTIL/
│   ├── Consola.java
│   ├── Lectura.java
│   ├── Validador.java
│   ├── Seguridad.java
│   ├── Persistencia.java
│   └── Proceso.java
└── VISTACONTROL/
    ├── INDEX.java
    ├── ControlClientes.java
    ├── ControlPaquetes.java
    ├── ControlVentas.java
    └── MenuUtilidades.java
```

## 🛠️ Tecnologías

- **Lenguaje:** Java (JDK 21)
- **IDE:** Apache NetBeans 21
- **Paradigma:** Programación orientada a objetos
- **Interfaz:** Consola (línea de comandos)
- **Control de versiones:** Git y GitHub

## ✅ Requisitos previos

- [JDK 21](https://adoptium.net/) o superior instalado.
- [Git](https://git-scm.com/) para clonar el repositorio.
- (Opcional) [Apache NetBeans](https://netbeans.apache.org/) para abrir el proyecto como proyecto de IDE.

## 🚀 Instalación y ejecución

### 1. Clonar el repositorio

```bash
git clone https://github.com/James20i789/StudyTracker.git
cd StudyTracker
```

> Si renombraste el repositorio, reemplaza `StudyTracker` por el nombre nuevo.

### 2. Ejecutar con NetBeans

1. Abre NetBeans y ve a **File → Open Project**.
2. Selecciona la carpeta clonada.
3. Haz clic derecho sobre el proyecto y elige **Run** (o pulsa `F6`).
4. Si te pide la clase principal, elige `VISTACONTROL.INDEX` en **Properties → Run → Main Class**.

### 3. Ejecutar desde la terminal

Desde la raíz del proyecto:

```bash
# Compilar
javac -d out -sourcepath src src/VISTACONTROL/INDEX.java

# Ejecutar
java -cp out VISTACONTROL.INDEX
```

En PowerShell, usa `\` en lugar de `/` para las rutas de los archivos fuente.

## 🕹️ Uso

Al iniciar, la aplicación muestra un menú por consola. Escribe el número de la opción que quieras y pulsa **Enter**. Desde allí puedes:

1. Gestionar clientes.
2. Gestionar paquetes turísticos.
3. Registrar y consultar ventas.
4. Usar el menú de utilidades (números pares, cuenta regresiva y promedio).

Las entradas se validan antes de procesarse, y si ingresas un valor fuera de rango el programa te lo vuelve a pedir.

## 🗺️ Mejoras futuras

- [ ] Pruebas unitarias con JUnit.
- [ ] Persistencia en base de datos.
- [ ] Reportes de ventas por cliente y por paquete.
- [ ] Interfaz gráfica de usuario.

## 🤝 Contribuciones

Las sugerencias son bienvenidas. Si quieres proponer un cambio:

1. Haz un *fork* del repositorio.
2. Crea una rama: `git checkout -b mejora/nombre-de-la-mejora`.
3. Haz tus cambios y un commit: `git commit -m "Describe tu cambio"`.
4. Sube la rama: `git push origin mejora/nombre-de-la-mejora`.
5. Abre un *Pull Request*.

## 📄 Licencia

Proyecto desarrollado con fines educativos y de práctica. Puedes añadir un archivo `LICENSE` si deseas definir una licencia de uso.

## Autor

<table>
  <tr>
    <td align="center" valign="middle" width="120">
      <a href="https://github.com/James20i789"><img src="https://avatars.githubusercontent.com/u/197356014?v=4" width="92" height="92" alt="Avatar de James Rios"></a>
    </td>
    <td valign="middle">
      <strong><code>@author JamesRios</code></strong><br>
      Programador en desarrollo | Autor de este proyecto | <strong> Study Tracker </strong>.
      <br><br>
      <a href="https://github.com/James20i789">@James20i789</a> · <a href="https://www.instagram.com/jamechouu.rs__/">Instagram</a> · <a href="https://web.facebook.com/james.alfredo.3979489/">Facebook</a>
    </td>
  </tr>
</table>

<sub>© 2026 James Rios</sub>

---

<div align="center">

⭐ Si este proyecto te resulta útil, no olvides dejar una estrella en el repositorio.

</div>
