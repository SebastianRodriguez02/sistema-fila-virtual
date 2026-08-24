# 🍽️ FilaVirtual - Sistema de Reservas

Un sistema interactivo por consola desarrollado en Java para gestionar la asignación de turnos, mesas y registro de clientes en un restaurante.

## 🚀 Características Principales

* **Registro Dinámico:** Permite ingresar datos de clientes (nombre, teléfono y cantidad de acompañantes) en tiempo real mediante teclado.
* **Flujo Continuo:** El sistema se mantiene activo validando la información a través de bucles de control, impidiendo que el usuario avance con campos vacíos.
* **Gestión de Recursos:** Administra el estado de las mesas y calcula dinámicamente la posición y tiempo del turno asignado.
* **Ticket Formateado:** Al finalizar el proceso, genera y muestra un resumen automático con todos los detalles de la reserva y el cliente.

## 🛠️ Tecnologías y Conceptos Aplicados

* **Lenguaje:** Java
* **Paradigma:** Programación Orientada a Objetos (POO)
* **Arquitectura:** Principios SOLID (Principio de Responsabilidad Única - SRP)
* **Conceptos Técnicos Demostrados:**
  * Clases, Objetos y Constructores.
  * Encapsulamiento de datos (modificadores `private`, métodos `get` y `set`).
  * Herencia y Sobreescritura de métodos ( `@Override` ).
  * Composición de objetos (orquestación de clases dentro de `Restaurante`).
  * Interactividad y limpieza de buffer de memoria usando la clase `Scanner`.
  * Control de flujo algorítmico mediante ciclos `while` e `if`.
  * Manejo de excepciones y prevención de errores del sistema mediante bloques `try-catch` para validar la entrada de datos numéricos.

## 💡 Sobre este Proyecto

Este proyecto integrador representa un hito en mi formación profesional como futuro Ingeniero de Software en UNIMINUTO. Se centró en abarcar el ciclo de vida completo del desarrollo: desde el modelado visual arquitectónico de requerimientos, hasta la codificación robusta aplicando estándares de calidad e integración de objetos.
