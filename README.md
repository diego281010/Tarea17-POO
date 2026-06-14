# MiTienda

Sistema de gestión de productos desarrollado en JavaFX utilizando FXML, CSS y Programación Orientada a Objetos.

## Descripción

MiTienda es una aplicación de escritorio que permite administrar productos mediante operaciones CRUD (Crear, Leer, Actualizar y Eliminar). El sistema cuenta con un módulo de inicio de sesión, un dashboard con menú lateral y una interfaz gráfica desarrollada con JavaFX.

El objetivo principal es aplicar conceptos de Programación Orientada a Objetos, JavaFX, FXML y CSS para construir una aplicación funcional con una interfaz moderna y organizada.

---

## Tecnologías Utilizadas

- Java 21
- JavaFX 21
- FXML
- CSS
- Scene Builder
- Maven
- Git y GitHub

---

## Funcionalidades Implementadas

### Inicio de Sesión
- Ingreso de usuario.
- Ingreso de contraseña.
- Selección de rol.
- Acceso al dashboard principal.

### Dashboard
- Menú lateral de navegación.
- Visualización del usuario autenticado.
- Visualización del rol seleccionado.

### Gestión de Productos
- Registrar productos.
- Actualizar productos.
- Eliminar productos.
- Limpiar formulario.
- Buscar productos por código.
- Visualizar productos en una tabla.

### Validaciones
- Campos obligatorios.
- Código de producto único.
- Selección obligatoria de categoría.
- Selección obligatoria de estado.
- Validación de datos numéricos.

---

## Estructura del Proyecto

```text
src
├── main
│   ├── java
│   │   └── com.example.mitienda
│   │       ├── Dashboard
│   │       ├── HelloApplication
│   │       ├── HelloController
│   │       ├── Launcher
│   │       ├── Producto
│   │       ├── ProductosController
│   │       └── Session
│   │
│   └── resources
│       ├── Dashboard
│       ├── hello-view
│       ├── Productos
│       ├── images
│       └── css
```

---

## Modelo de Datos

### Producto

```java
Producto
├── codigo
├── nombre
├── categoria
├── precio
├── stock
└── estado
```

---

## Capturas de Pantalla


### Login

<img src="src/main/resources/com/example/mitienda/login.png" width="280" height="300"/>

### Dashboard

<img src="src/main/resources/com/example/mitienda/dashboard.png" width="480"/>

---

## Instalación y Ejecución

### Clonar el repositorio

```bash
git clone https://github.com/usuario/mitienda.git
```

### Acceder al proyecto

```bash
cd mitienda
```

### Ejecutar con Maven

```bash
mvn clean javafx:run
```

O ejecutar directamente la clase principal:

```text
Main.java
```

---

## Objetivos del Proyecto

- Aplicar los principios de Programación Orientada a Objetos.
- Desarrollar interfaces gráficas utilizando JavaFX.
- Implementar operaciones CRUD utilizando estructuras de datos.
- Utilizar FXML y CSS para separar la lógica de negocio de la interfaz gráfica.
- Gestionar versiones del proyecto mediante Git y GitHub.

---

## Autor

**Diego Almeida**

---