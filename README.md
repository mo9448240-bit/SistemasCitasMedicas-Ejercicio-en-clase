# Sistema Básico de Citas Médicas JavaFX

## Descripción del proyecto

Este proyecto consiste en una aplicación de escritorio desarrollada en JavaFX para la gestión básica de citas médicas en un consultorio.

La aplicación permite registrar citas de pacientes, consultar la información mediante una tabla, cancelar citas, guardar los datos en un archivo de texto y cargarlos nuevamente cuando sea necesario.

## Objetivo

Aplicar los conocimientos aprendidos en programación orientada a objetos, interfaces gráficas con JavaFX, manejo de eventos, colecciones, archivos y validaciones.

## Funcionalidades principales

- Registro de citas médicas.
- Validación de campos obligatorios.
- Control de código de cita repetido.
- Validación de cédula y teléfono numéricos.
- Selección de médico, especialidad, fecha y estado.
- Visualización de citas en un TableView.
- Cancelación de citas sin eliminar registros.
- Guardado de información en archivo de texto.
- Carga de citas almacenadas.
- Manejo de errores mediante excepciones y mensajes de alerta.

## Tecnologías utilizadas

- Java
- JavaFX
- FXML
- Programación Orientada a Objetos
- Manejo de archivos de texto
- Git y GitHub

## Organización del proyecto

- `Main`: clase principal que inicia la aplicación JavaFX.
- `PrincipalController`: controla los eventos y la lógica de la interfaz.
- `Cita`: clase que representa la información de cada cita.
- `ArchivoCitas`: encargado de guardar y cargar los datos.
- `HorarioOcupadoException`: excepción personalizada para evitar citas duplicadas.

## Aprendizaje obtenido

Durante el desarrollo del proyecto se aplicaron conceptos de interfaces gráficas, conexión entre FXML y controladores, manejo de colecciones, validaciones y persistencia básica de información mediante archivos.

Este trabajo permitió reforzar la lógica de programación y la creación de una aplicación funcional utilizando JavaFX.