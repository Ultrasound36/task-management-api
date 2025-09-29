# Task Management API - Arquitectura Hexagonal

Este proyecto es una API REST para gestionar tareas implementada con **Spring Boot 3.2.0**, **Java 17**, siguiendo los principios de **arquitectura hexagonal** (Ports & Adapters) y el enfoque **API First** con **OpenAPI**.

## 🏗️ Arquitectura Hexagonal

El proyecto implementa una arquitectura hexagonal con las siguientes capas:

### 📦 Capas del Sistema

#### 1. **Domain Layer** (Núcleo del negocio)
- **Ubicación**: `com.example.taskmanagement.domain`
- **Responsabilidad**: Contiene la lógica de negocio pura sin dependencias externas
- **Componentes**:
  - **Entities**: `User`, `Task`, `Role`, `Permission`
  - **Ports (Interfaces)**: `UserRepository`, `TaskRepository`, `RoleRepository`
  - **Use Cases**: `AuthenticationUseCase`, `TaskManagementUseCase`, `UserManagementUseCase`

#### 2. **Application Layer** (Casos de uso)
- **Ubicación**: `com.example.taskmanagement.application`
- **Responsabilidad**: Orquesta la lógica de negocio y coordina entre el dominio y la infraestructura
- **Servicios**:
  - `AuthenticationService`: Manejo de autenticación JWT
  - `UserManagementService`: Gestión de usuarios y roles
  - `TaskManagementService`: Operaciones CRUD de tareas

#### 3. **Infrastructure Layer** (Adaptadores)
- **Ubicación**: `com.example.taskmanagement.infrastructure`
- **Responsabilidad**: Implementa los puertos del dominio con tecnologías específicas
- **Subdivisiones**:
  - **Persistence**: Entidades JPA y repositorios Spring Data
  - **Web**: Controladores REST y DTOs
  - **Security**: Configuración JWT y Spring Security
  - **Mappers**: MapStruct para conversión entre DTOs y entidades

## 🚀 Tecnologías y Dependencias

- **Framework**: Spring Boot 3.2.0
- **Java**: JDK 17
- **Build Tool**: Maven
- **Persistencia**: Spring Data JPA + Hibernate
- **Base de Datos**: H2 (desarrollo) / PostgreSQL (producción)
- **Seguridad**: Spring Security 6 + JWT
- **Mapeo**: MapStruct
- **Documentación**: SpringDoc OpenAPI 3
- **Validación**: Bean Validation
- **Testing**: JUnit 5 + Mockito

## 📁 Estructura del Proyecto

```
src/
├── main/
│   ├── java/com/example/taskmanagement/
│   │   ├── domain/                    # Capa de Dominio
│   │   │   ├── model/                 # Entidades de negocio
│   │   │   ├── port/                  # Interfaces (Puertos)
│   │   │   └── usecase/               # Casos de uso
│   │   ├── application/               # Capa de Aplicación
│   │   │   └── service/               # Servicios de aplicación
│   │   ├── infrastructure/            # Capa de Infraestructura
│   │   │   ├── persistence/           # Adaptadores JPA
│   │   │   ├── web/                   # Controladores REST
│   │   │   ├── security/              # Configuración seguridad
│   │   │   └── mapper/                # Mappers MapStruct
│   │   └── config/                    # Configuraciones
│   └── resources/
│       ├── application*.yml           # Configuraciones por perfil
│       ├── test-openapi-task-jwt.yaml # Especificación OpenAPI
│       └── db/migration/              # Scripts Flyway
└── test/                              # Pruebas unitarias e integración
```

## ⚙️ Configuración y Ejecución

### Requisitos Previos
- **Java 17** o superior
- **Maven 3.8+**

### Variables de Entorno
```bash
# JWT Configuration
JWT_SECRET=mySecretKeyForTaskManagementApiWithArchitectureHexagonal
JWT_ACCESS_TOKEN_VALIDITY=3600
JWT_REFRESH_TOKEN_VALIDITY=86400

# Database Configuration (Producción)
DB_URL=jdbc:postgresql://localhost:5432/task_management
DB_USERNAME=your_db_username
DB_PASSWORD=your_db_password
```

### Ejecutar la Aplicación

#### Modo Desarrollo (H2 en memoria)
```bash
mvn spring-boot:run
```

#### Modo Producción (PostgreSQL)
```bash
mvn spring-boot:run -Dspring.profiles.active=prod
```

### Compilar el Proyecto
```bash
mvn clean compile
```

### Ejecutar Pruebas
```bash
mvn test
```

### Generar JAR
```bash
mvn clean package
java -jar target/task-management-api-1.0.0.jar
```

## 🔗 Endpoints Principales

### Autenticación
- `POST /api/auth/login` - Iniciar sesión
- `POST /api/auth/register` - Registrar usuario
- `POST /api/auth/refresh` - Renovar token

### Gestión de Tareas
- `GET /api/tasks` - Listar tareas
- `POST /api/tasks` - Crear tarea
- `GET /api/tasks/{id}` - Obtener tarea
- `PUT /api/tasks/{id}` - Actualizar tarea
- `DELETE /api/tasks/{id}` - Eliminar tarea

### Gestión de Usuarios
- `GET /api/users` - Listar usuarios
- `GET /api/users/{id}` - Obtener usuario
- `PUT /api/users/{id}` - Actualizar usuario

## 📚 Documentación API

Una vez ejecutada la aplicación:

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/v3/api-docs
- **Console H2** (desarrollo): http://localhost:8080/h2-console

## 🧪 Testing

### Estructura de Pruebas
- **Unit Tests**: Pruebas de servicios y lógica de negocio
- **Integration Tests**: Pruebas de controladores con @WebMvcTest
- **Repository Tests**: Pruebas de persistencia con @DataJpaTest

### Ejecutar Pruebas Específicas
```bash
# Todas las pruebas
mvn test

# Pruebas de un paquete específico
mvn test -Dtest="com.example.taskmanagement.controller.*"

# Prueba específica
mvn test -Dtest="AuthControllerTest"
```

## 🔒 Seguridad

### Autenticación JWT
- **Algoritmo**: HS512
- **Token de acceso**: 1 hora de validez
- **Token de renovación**: 24 horas de validez
- **Header**: `Authorization: Bearer <token>`

### Roles y Permisos
- **ADMIN**: Acceso completo al sistema
- **USER**: Operaciones básicas de tareas
- **MANAGER**: Gestión de equipos y asignación de tareas

## 📊 Monitoreo y Métricas

Endpoints de actuator habilitados:
- `/actuator/health` - Estado de la aplicación
- `/actuator/info` - Información de la aplicación  
- `/actuator/metrics` - Métricas de rendimiento

## 🔧 Profiles de Configuración

### Development (`dev`)
- Base de datos H2 en memoria
- Logs detallados habilitados
- Console H2 habilitada

### Production (`prod`)
- Base de datos PostgreSQL
- Configuración optimizada para producción
- Logs de nivel INFO

## 📋 Datos de Prueba

La aplicación incluye datos iniciales para testing:

### Usuarios de Prueba
- **Admin**: `admin@example.com` / `admin123`
- **Manager**: `manager@example.com` / `manager123`  
- **User**: `user@example.com` / `user123`

## 🏗️ Principios de Arquitectura Hexagonal Aplicados

1. **Inversión de Dependencias**: El dominio no depende de la infraestructura
2. **Separación de Responsabilidades**: Cada capa tiene una responsabilidad específica
3. **Puertos y Adaptadores**: Interfaces definen contratos, adaptadores los implementan
4. **Testabilidad**: Fácil mockeo de dependencias externas
5. **Flexibilidad**: Posibilidad de cambiar tecnologías sin afectar el dominio

## 🤝 Contribuciones

Las contribuciones son bienvenidas. Para contribuir:

1. Fork el repositorio
2. Crea una rama feature (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

## 📄 Licencia

Este proyecto está bajo la Licencia MIT. Ver `LICENSE` para más detalles.

## 👥 Equipo de Desarrollo

- **Arquitectura**: Hexagonal (Ports & Adapters)
- **Patrón**: API First con OpenAPI
- **Principios**: SOLID, Clean Architecture, DDD

---

**Generado con Spring Boot 3.2.0 + Java 17 + Arquitectura Hexagonal** 🚀