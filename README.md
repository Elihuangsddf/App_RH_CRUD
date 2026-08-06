# RH App

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)
![Firebase](https://img.shields.io/badge/Firebase-FFCA28?style=for-the-badge&logo=firebase&logoColor=black)
![Material Design 3](https://img.shields.io/badge/Material%20Design%203-6750A4?style=for-the-badge&logo=materialdesign&logoColor=white)
![React](https://img.shields.io/badge/React-61DAFB?style=for-the-badge&logo=react&logoColor=black)
![Vite](https://img.shields.io/badge/Vite-646CFF?style=for-the-badge&logo=vite&logoColor=white)
![TailwindCSS](https://img.shields.io/badge/TailwindCSS-06B6D4?style=for-the-badge&logo=tailwindcss&logoColor=white)

Sistema de gestión de Recursos Humanos disponible en dos plataformas: **aplicación Android nativa** y **aplicación web**. Ambas versiones comparten la misma base de datos en **Firebase Firestore**, permitiendo administrar empleados, puestos, horarios y más desde cualquier dispositivo.

---

## 📱 Parte Android

### Vista general

Aplicación Android para la gestión de Recursos Humanos, centrada en dos módulos principales: Empleados y Puestos. Está desarrollada con **Jetpack Compose** y **Firebase Firestore**, con una interfaz clara, moderna y pensada para un contexto académico o de portafolio.

### Funcionalidades (Android)

- Gestión de empleados y puestos.
- Operaciones CRUD completas.
- Sincronización con Firebase Firestore.
- Interfaz construida con Jetpack Compose y Material Design 3.
- Autenticación simulada, lista para evolucionar a Firebase Auth si se necesita.
- Soporte básico para español e inglés.

### Requisitos (Android)

- Android Studio Ladybug o superior.
- Java 11 o superior.
- Una cuenta de Firebase con un proyecto creado.

### Instalación y configuración (Android)

1. Crea un proyecto en [Firebase Console](https://console.firebase.google.com/).
2. Registra una aplicación Android usando el paquete `com.example.examen2docorte`.
3. Descarga el archivo `google-services.json` y colócalo dentro de la carpeta `app/`.
4. Activa **Cloud Firestore** y configura las reglas de seguridad según tu entorno.
5. Abre el proyecto en Android Studio y sincroniza Gradle.
6. Ejecuta la aplicación en un emulador o dispositivo físico.

### Estructura del proyecto (Android)

- `ui/screens/`: Pantallas principales como Login, Dashboard, Empleados y Puestos.
- `viewmodels/`: Estado de la interfaz y lógica de presentación.
- `services/`: Acceso a datos y comunicación con Firestore.
- `models/`: Modelos de datos como Empleado y Puesto.

### Tecnologías utilizadas (Android)

- Kotlin.
- Jetpack Compose.
- Firebase Firestore.
- Material Design 3.

---

## 🌐 Parte Web

### Vista general

Versión web del sistema de Recursos Humanos, ubicada en la carpeta `web/`. Desarrollada con **React 19 + Vite** y consume la misma base de datos **Firebase Firestore**, ofreciendo funcionalidades CRUD completas desde el navegador con una interfaz responsiva moderna.

### Funcionalidades (Web)

- Dashboard con métricas y resumen general del sistema.
- Directorio de empleados con búsqueda y visualización en tarjetas.
- Módulo de Empleados con operaciones CRUD completas.
- Módulo de Puestos con operaciones CRUD completas.
- Módulo de Horarios del personal.
- Módulo de Gestión integrada.
- Sincronización en tiempo real con Firebase Firestore.
- Interfaz responsiva con TailwindCSS.

### Tecnologías utilizadas (Web)

- React 19.
- Vite 8.
- TailwindCSS 4.
- Firebase 12 (Firestore).
- React Router DOM 7.
- React Hot Toast.
- Lucide React (iconografía).

### Instalación y ejecución (Web)

```bash
# Desde la raíz del proyecto
cd web
npm install
npm run dev
```

Asegúrate de tener el archivo de configuración de Firebase correctamente configurado en `web/src/config/`.

### Estructura del proyecto (Web)

```
web/
├── src/
│   ├── pages/          # Páginas principales (Dashboard, Employees, Positions, Schedules…)
│   ├── components/     # Componentes reutilizables (layout, comunes)
│   ├── services/       # Acceso a datos y comunicación con Firestore
│   ├── contexts/       # Contextos globales de React
│   ├── hooks/          # Custom hooks
│   ├── utils/          # Utilidades generales
│   └── config/         # Configuración de Firebase
├── public/
├── index.html
├── vite.config.js
└── package.json
```

---

## 🔒 Seguridad

- El archivo `google-services.json` está incluido en `.gitignore` para evitar subir credenciales al repositorio.
- No compartas archivos sensibles como `.jks`, `local.properties` ni las credenciales de Firebase.

---

## 📸 Evidencias (UI) — Android

A continuación se muestran capturas de las principales pantallas de la aplicación Android. Las imágenes están en la carpeta `Evidencias (UI)` del repositorio.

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

<<<<<<< HEAD
---

## 📸 Evidencias (UI) — Web

A continuación se muestran capturas de las principales vistas de la aplicación web. Las imágenes están en la carpeta `EvidenciasWeb (UI)` del repositorio.

- **Dashboard (Web):** Vista general con métricas, tarjetas resumen y accesos rápidos a los módulos del sistema.

	![Dashboard](EvidenciasWeb%20%28UI%29/Dasboard.png)

- **Directorio (Web):** Directorio de empleados con visualización en tarjetas, información de contacto y búsqueda integrada.

	![Directorio](EvidenciasWeb%20%28UI%29/Directorio.png)

- **Gestión (Web):** Vista del módulo de gestión de recursos humanos integrado.

	![Gestion](EvidenciasWeb%20%28UI%29/Gestion.png)

- **Horarios (Web):** Módulo de administración y visualización de horarios del personal.

	![Horarios](EvidenciasWeb%20%28UI%29/Horarios.png)

- **Agregar Empleado (Web):** Formulario web para registrar un nuevo empleado con validación de campos.

	![AddEmpleado](EvidenciasWeb%20%28UI%29/AddEmpleado.png)

- **Editar Empleado (Web):** Formulario web para modificar los datos de un empleado existente.

	![EditarEmpleado](EvidenciasWeb%20%28UI%29/EditarEmpleado.png)

---

## 📬 Contacto

Si tienes alguna pregunta, feedback o propuesta, puedes escribirme:

- **Correo:** elihuangper@gmail.com
- **LinkedIn:** [Elihú Neftalí Ángeles Pérez](https://www.linkedin.com/in/elihú-neftalí-ángeles-pérez-866942377)
=======

>>>>>>> 101bc81216099be339c0df3e597736660eefbdd8
