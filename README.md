# Portal Votos - Backend Java

Esqueleto de proyecto Spring Boot para portal de votaciones con exportación CSV y procesamiento Python.

Carpeta principal: `backend-java`

Cómo ejecutar (resumen):

1. Configura PostgreSQL con la BD `portal_votos` y credenciales en `src/main/resources/application.properties`.
2. Ejecuta `mvn spring-boot:run` desde `backend-java`.
3. Usa los endpoints para crear votos, generar exportaciones y procesar CSV.

Los scripts Python están en `python-scripts/services` y los CSV exportados en `python-scripts/exports`.
