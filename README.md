# Traceo distribuido



Ejemplo de traceo distribuido con OpenTelemetry, Jaeguer y Spring Boot

\# 🚀 OpenTelemetry Discovery: Usuario-Recepción-Service



Este proyecto es una implementación de referencia para demostrar la \*\*trazabilidad distribuida\*\* y la \*\*propagación de contexto (Baggage)\*\* en una arquitectura de microservicios utilizando Spring Boot 2.7.



\## 📋 Flujo de la Operación



El sistema permite rastrear una petición desde el origen hasta el servicio final, manteniendo el mismo `TraceID` y compartiendo metadatos del usuario a través de la red.
Este sistema emula la peticion de un cliente al identificarse en una recepcion de un hotel por medio de un tipo de petición que obtiene como respuesta un servicio de cena, almuerzo o desayuno.



1\. \*\*Usuarios-API (8080):\*\* Inicia la traza y crea el "equipaje" (`Baggage`) con los datos del usuario.

2\. \*\*Recepcion-API (8081):\*\* Recibe la petición, extrae los datos del `Baggage` y decide el tipo de servicio.

3\. \*\*Servicio-Final (8082):\*\* Ejecuta la lógica final basada en la información propagada.



\---



\## 🛠️ Requisitos Técnicos



\* \*\*Java:\*\* 21

\* \*\*Framework:\*\* Spring Boot 2.7.1

\* \*\*Observabilidad:\*\* Spring Cloud Sleuth con OpenTelemetry (OTel)

\* \*\*Infraestructura:\*\* Docker Desktop (para el colector y Jaeger)



\---
\## 🚦 Endpoint para Jaegger y métricas:

http://localhost:16686/search


\## 🚦 Endpoint de Prueba



Para ejecutar el flujo completo y validar la propagación, utiliza la siguiente URL:



```bash

curl -X GET "http://localhost:8080/usuarios/juan?tipoPeticion=cena"

