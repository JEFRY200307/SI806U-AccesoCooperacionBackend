# Modulo Acceso a Cooperacion - Backend

Backend Spring Boot (MVC + REST) para consultar y actualizar cronogramas y documentos de postulacion en concursos.

## Estandar de respuesta de la API

Todos los endpoints responden con el mismo contrato:

```json
{
  "success": true,
  "data": {},
  "errors": null
}
```

En caso de error:

```json
{
  "success": false,
  "data": null,
  "errors": {
    "code": "BAD_REQUEST",
    "message": "Detalle del error"
  }
}
```

## Requisitos

- Java 17
- SQL Server disponible
- Maven Wrapper (`mvnw.cmd`)

## Configuracion

Variables de entorno recomendadas (produccion/CI):

- `DB_URL` (ejemplo: `jdbc:sqlserver://localhost:1433;databaseName=acceso_cooperacion;encrypt=true;trustServerCertificate=true`)
- `DB_USERNAME` (ejemplo: `sa`)
- `DB_PASSWORD` (tu password real de SQL Server)

Para desarrollo local tambien puedes usar `.env` (no se versiona):

1. Copia `.env.example` a `.env`.
2. Completa `DB_USERNAME` y `DB_PASSWORD`.
3. Ejecuta la app normalmente.

## Endpoints principales

- `GET /api/concursos/{concursoId}/postulacion`
- `PUT /api/concursos/{concursoId}/cronogramas/{cronogramaId}`
- `POST /api/concursos/{concursoId}/documentos`
- `PUT /api/concursos/{concursoId}/documentos/{documentoId}`

## Ejemplos de payload

### Actualizar cronograma (PUT)

```json
{
  "actividad": "Postulacion",
  "fechaInicio": "2026-05-01",
  "fechaFin": "2026-05-15",
  "observacion": "Nueva ampliacion"
}
```

### Crear/actualizar documento (POST/PUT)

```json
{
  "nombreDocumento": "Carta de compromiso",
  "obligatorio": true,
  "descripcion": "Documento firmado por el responsable"
}
```

## Ejecutar

```powershell
.\mvnw.cmd spring-boot:run
```

## Probar

```powershell
.\mvnw.cmd test
```

## Swagger

- UI: `http://localhost:8080/docs`
- OpenAPI JSON: `http://localhost:8080/api-docs`
