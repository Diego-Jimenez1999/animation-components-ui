# Animation Components UI 🚀

Librería de componentes Swing con animaciones fluidas y placeholders flotantes para aplicaciones Java modernas.

![Demo de componentes](assets/Demo.gif)

## ✨ Características

- **FloatingPlaceholders:** Etiquetas que se desplazan cuando el usuario interactúa con el campo.
- **ComponentAnimator:** Motor de animaciones para desplazamientos (Izquierda, Derecha, etc.).
- **SecureVisibilityField:** Campo de contraseña con opción de visibilidad integrada.
- **Menús Laterales Animados:** Implementación sencilla de paneles deslizantes.

## 🛠️ Requisitos

- Java 17 o superior.
- Maven 3.6+.

## 🚀 Instalación

Clona este repositorio y compila el proyecto:

```bash
git clone https://github.com/tu-usuario/animation-components.git
cd animation-components
mvn install
```

## 💻 Ejemplo de uso

Para añadir un placeholder flotante a un `JTextField`:

```java
JTextField userField = new JTextField();
new FloatingPlaceholder("Nombre de usuario", userField);
```

## 📖 Generar Documentación

Para generar el Javadoc detallado de la API:

```bash
mvn javadoc:javadoc
```

## 📄 Licencia

Este proyecto está bajo la Licencia MIT.