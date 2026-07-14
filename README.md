# RH App

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)
![Firebase](https://img.shields.io/badge/Firebase-FFCA28?style=for-the-badge&logo=firebase&logoColor=black)
![Material Design 3](https://img.shields.io/badge/Material%20Design%203-6750A4?style=for-the-badge&logo=materialdesign&logoColor=white)

Aplicación Android para la gestión de Recursos Humanos, centrada en dos módulos principales: Empleados y Puestos. Está desarrollada con Jetpack Compose y Firebase Firestore, con una interfaz clara, moderna y pensada para que se vea bien en un contexto académico o de portafolio.

## Vista general

Este proyecto permite administrar información básica del personal y de los puestos de trabajo desde una experiencia limpia y ordenada. La lógica está separada por capas para que el código sea más claro, más reutilizable y más cómodo de evolucionar.

## Funcionalidades

- Gestión de empleados y puestos.
- Operaciones CRUD completas.
- Sincronización con Firebase Firestore.
- Interfaz construida con Jetpack Compose y Material Design 3.
- Autenticación simulada, lista para evolucionar a Firebase Auth si se necesita.
- Soporte básico para español e inglés.

## Requisitos

- Android Studio Ladybug o superior.
- Java 11 o superior.
- Una cuenta de Firebase con un proyecto creado.

## Instalación y configuración

Si vas a clonar el proyecto o adaptarlo para tu propio repositorio, sigue estos pasos:

1. Crea un proyecto en [Firebase Console](https://console.firebase.google.com/).
2. Registra una aplicación Android usando el paquete `com.example.examen2docorte`.
3. Descarga el archivo `google-services.json` y colócalo dentro de la carpeta `app/`.
4. Activa **Cloud Firestore** y configura las reglas de seguridad según tu entorno.
5. Abre el proyecto en Android Studio y sincroniza Gradle.
6. Ejecuta la aplicación en un emulador o dispositivo físico.

## Uso

Una vez iniciada la app, puedes navegar entre las pantallas principales para consultar, agregar, editar o eliminar registros de empleados y puestos. La interfaz está pensada para que el flujo sea directo y fácil de entender.

## Estructura del proyecto

- `ui/screens/`: Pantallas principales como Login, Dashboard, Empleados y Puestos.
- `viewmodels/`: Estado de la interfaz y lógica de presentación.
- `services/`: Acceso a datos y comunicación con Firestore.
- `models/`: Modelos de datos como Empleado y Puesto.

## Seguridad

- El archivo `google-services.json` está incluido en `.gitignore` para evitar subir credenciales al repositorio.
- No compartas archivos sensibles como `.jks` o `local.properties`.

## Tecnologías utilizadas

- Kotlin.
- Jetpack Compose.
- Firebase Firestore.
- Material Design 3.

## Cierre

Este proyecto está pensado como una base funcional y ordenada para una app académica de Recursos Humanos. Si quieres, después puedo ayudarte a convertirlo en un README más visual con capturas reales, sección de demo y una presentación tipo portafolio.

## Contacto

Si tienes alguna pregunta, feedback o propuesta, puedes escribirme:

- **Correo:** elihuangper@gmail.com
- **LinkedIn:** [Elihú Neftalí Ángeles Pérez](https://www.linkedin.com/in/elihú-neftalí-ángeles-pérez-866942377)

## Evidencias (UI)

A continuación se muestran capturas de las principales pantallas de la aplicación. Las imágenes están en la carpeta `Evidencias (UI)` del repositorio.

- **Login (ES):** Pantalla de inicio de sesión en español con selector de idioma, campos `Usuario` y `Contraseña`, y botón `Entrar`.

	![Login_ES](Evidencias%20%28UI%29/Login_ES.png)

- **Login (EN):** Pantalla de inicio de sesión en inglés con layout y controles equivalentes.

	![Login_EN](Evidencias%20%28UI%29/Login_EN.png)

- **Menú Principal / Dashboard:** Vista principal con módulos (`Puestos`, `Empleados`) accesibles mediante tarjetas.

	![Dashboard](Evidencias%20%28UI%29/Dashboard.png)

- **Lista de Empleados:** Listado de empleados con tarjetas que muestran nombre, correo, puesto y acciones de editar/eliminar. Botón flotante para agregar nuevo empleado.

	![Empleados](Evidencias%20%28UI%29/Empleados.png)

- **Agregar Empleado:** Formulario para registrar un nuevo empleado (Nombre, Apellido, Correo electrónico, Puesto asignado).

	![Add_Empleado](Evidencias%20%28UI%29/Add_Empleado.png)

- **Lista de Puestos:** Listado de puestos con tarjetas que muestran nombre, descripción, etiqueta de departamento y acciones.

	![Puestos](Evidencias%20%28UI%29/Puestos.png)

- **Agregar Puesto:** Formulario para crear un nuevo puesto (Nombre del Puesto, Departamento, Descripción opcional).

	![Add_Puesto](Evidencias%20%28UI%29/Add_Puesto.png)

Si deseas, puedo optimizar las miniaturas, añadir subtítulos con anotaciones o generar una galería separada en HTML para presentar estas evidencias de forma más visual.
