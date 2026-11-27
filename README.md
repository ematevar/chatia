# ChatIA

API REST desarrollada con Spring Boot 4, Spring AI, arquitectura hexagonal y persistencia en MySQL. Recibe consultas por HTTP, las envía a un modelo de inteligencia artificial, almacena cada conversación en base de datos y expone endpoints para historial, chistes por tema y resumen de conversaciones.

## Tecnologías

- Java 17
- Spring Boot 4.1.3
- Spring AI 2.0.3
- Spring Data JPA y MySQL Connector/J
- Maven (wrapper incluido)

## Arquitectura hexagonal

El proyecto separa la lógica de negocio de los detalles técnicos siguiendo tres reglas: las dependencias apuntan hacia adentro, toda comunicación con el dominio cruza por un puerto y cada adaptador traduce entre el mundo externo y el dominio.

```text
com.ejemplo.chatia
├── ChatiaApplication.java
├── domain
│   ├── exception/MensajeInvalidoException.java
│   ├── model/Consulta.java
│   └── port
│       ├── in/ChatUseCase.java
│       └── out/
│           ├── ConsultaRepositoryPort.java
│           └── IaPort.java
├── application
│   └── service/ChatService.java
└── infrastructure
    ├── adapter
    │   ├── in/web/
    │   │   ├── ChatRestController.java
    │   │   └── GlobalExceptionHandler.java
    │   └── out/
    │       ├── ai/
    │       │   ├── FakeIaAdapter.java
    │       │   └── OpenAiAdapter.java
    │       └── jpa/
    │           ├── ConsultaEntity.java
    │           ├── ConsultaJpaAdapter.java
    │           └── ConsultaJpaRepository.java
    └── config/BeanConfig.java
```

## Requisitos previos

- JDK 17 o superior
- MySQL 8 o MariaDB (por ejemplo, XAMPP en el puerto 3306)
- Opcional: clave de API de OpenAI o de Google Gemini

## Configuración de la base de datos

Crea la base de datos en MySQL antes de iniciar la aplicación:

```sql
CREATE DATABASE IF NOT EXISTS chatia_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;
```

Las credenciales por defecto en `src/main/resources/application.properties` usan el usuario `root` y la contraseña tomada de la variable de entorno `MYSQL_PASSWORD` (vacía por defecto para XAMPP).

## Proveedores de inteligencia artificial

La aplicación soporta tres modos mediante perfiles de Spring, sin modificar `domain` ni `application`:

1. **Perfil `demo` (activo por defecto):** usa `FakeIaAdapter` para probar todos los endpoints sin consumir cuota ni configurar claves.
2. **Perfil `gemini`:** cambia `spring.profiles.active=gemini` y define la variable de entorno `GEMINI_API_KEY`. Reutiliza `OpenAiAdapter` apuntando al endpoint compatible con OpenAI de Google Gemini (`application-gemini.properties`).
3. **OpenAI:** comenta `spring.profiles.active=demo` y define la variable de entorno `OPENAI_API_KEY`.

## Ejecución

Desde la raíz del proyecto:

```bash
./mvnw spring-boot:run
```

En Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

## Endpoints

| Método | Ruta | Descripción |
| :--- | :--- | :--- |
| `POST` | `/api/chat` | Envía una pregunta a la IA y guarda la consulta en MySQL. |
| `GET` | `/api/chat/historial` | Lista todas las consultas guardadas conservando su fecha original. |
| `GET` | `/api/chat/chiste?tema=redes` | Genera un chiste corto sobre el tema indicado. |
| `GET` | `/api/chat/resumen` | Resume en 3 líneas las conversaciones almacenadas en el historial. |

### Ejemplo de petición

```bash
curl -X POST http://localhost:8080/api/chat \
  -H "Content-Type: application/json" \
  -d '{"mensaje": "¿Qué es la arquitectura hexagonal?"}'
```

Si `mensaje` está ausente, vacío o supera los 1000 caracteres, `ChatService` lanza `MensajeInvalidoException` y `GlobalExceptionHandler` devuelve HTTP `400 Bad Request`.
