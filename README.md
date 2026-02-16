# Checkout API - Sistema de Descuentos

API REST para implementación de procesos de checkout con aplicación de descuentos dinámicos. Sistema diseñado siguiendo principios de arquitectura hexagonal (puertos y adaptadores) orientado a la escalabilidad y flexibilidad en la creación y aplicación de descuentos.

## 📋 Características Principales

- **Aplicación de descuentos múltiples**: Descuentos por método de pago, códigos promocionales y estrategias personalizadas, fácilmente escalable.
- **Arquitectura Hexagonal**: Separación de capas de dominio, aplicación e infraestructura
- **Validaciones robustas**: Validación de datos de entrada con feedback claro
- **Documentación interactiva**: Swagger UI completamente configurado
- **Principios DDD**: Domain-Driven Design aplicado en el modelo de dominio
- **API REST**: Endpoints RESTful con manejo de errores estándar

## 🔧 Requisitos Previos

Antes de ejecutar el proyecto, asegúrate de tener instalado:

- **Java 21** o superior
  - Verifica tu versión: `java -version`
  - Descarga desde: https://adoptium.net/ o https://www.oracle.com/java/
  - Agrega al path

> **Nota**: El proyecto incluye Maven Wrapper (`mvnw`), por lo que **NO necesitas tener Maven instalado** en tu sistema.

## 🚀 Instalación y Ejecución

### 1. Clonar o descargar el proyecto

```bash
cd /ruta/del/proyecto/checkout
```

### 2. Dar permisos de ejecución al Maven Wrapper (solo en macOS/Linux)

```bash
chmod +x mvnw
```

### 3. Compilar el proyecto

```bash
./mvnw clean install
```

En Windows:

```cmd
mvnw.cmd clean install
```

### 4. Ejecutar la aplicación

```bash
./mvnw spring-boot:run
```

En Windows:

```cmd
mvnw.cmd spring-boot:run
```

La aplicación se iniciará en: **http://localhost:8000**

### 5. Verificar que la aplicación está corriendo

```bash
curl http://localhost:8000/swagger-ui.html
```

O abre en tu navegador: http://localhost:8000/swagger-ui.html

## 📚 Documentación de la API

### Swagger UI (Interfaz Interactiva)

Una vez que la aplicación esté corriendo, accede a la documentación interactiva:

**Swagger UI:** http://localhost:8000/swagger-ui.html

Desde aquí puedes:

- Ver todos los endpoints disponibles
- Probar las peticiones directamente desde el navegador
- Ver ejemplos de request y response
- Consultar los esquemas de datos

### OpenAPI Specification

- **JSON**: http://localhost:8000/v1/api-docs
- **YAML**: http://localhost:8000/v1/api-docs.yaml

## 🔌 Endpoints Disponibles

### POST `/discountCheckout/process`

Procesa un carrito de compra aplicando todos los descuentos disponibles.

#### Request Body

```json
{
  "cartId": "CART-12345",
  "items": [
    {
      "id": "p-001",
      "quantity": 2
    },
    {
      "id": "p-002",
      "quantity": 1
    }
  ],
  "shippingAddress": {
    "street": "Av. Siempre Viva 742",
    "city": "Springfield",
    "zoneId": "ZONE-A"
  },
  "paymentMethod": "CREDIT",
  "promoCode": "SUMMER2026"
}
```

#### Parámetros

| Campo                    | Tipo    | Requerido | Descripción                           |
| ------------------------ | ------- | --------- | ------------------------------------- |
| `cartId`                 | String  | Sí        | Identificador único del carrito       |
| `items`                  | Array   | Sí        | Lista de productos con sus cantidades |
| `items[].id`             | String  | Sí        | ID del producto                       |
| `items[].quantity`       | Integer | Sí        | Cantidad (1-1000)                     |
| `shippingAddress`        | Object  | Sí        | Dirección de envío                    |
| `shippingAddress.street` | String  | Sí        | Calle y número                        |
| `shippingAddress.city`   | String  | Sí        | Ciudad                                |
| `shippingAddress.zoneId` | String  | Sí        | Código de zona                        |
| `paymentMethod`          | String  | Sí        | CREDIT, DEBIT, CASH                   |
| `promoCode`              | String  | No        | Código promocional opcional           |

#### Response Exitoso (200 OK)

```json
{
  "cartId": "CART-12345",
  "subtotal": 250000,
  "discountsApplied": [
    {
      "description": "Descuento por método de pago",
      "amount": 15500
    },
    {
      "description": "Código promocional SUMMER2026",
      "amount": 20000
    }
  ],
  "totalDiscount": 35500,
  "total": 214500,
  "paymentMethod": "CREDIT",
  "confirmed": true,
  "message": "Checkout procesado exitosamente con 2 descuentos aplicados",
  "status": "SUCCESS"
}
```

#### Códigos de Respuesta

| Código | Descripción                                              |
| ------ | -------------------------------------------------------- |
| 200    | Checkout procesado exitosamente                          |
| 400    | Datos inválidos (carrito vacío, método de pago inválido) |
| 404    | Producto no encontrado                                   |
| 500    | Error interno del servidor                               |

## 💻 Ejemplos de Uso con cURL

### Ejemplo 1: Checkout con código promocional

```bash
curl -X POST http://localhost:8000/discountCheckout/process \
  -H "Content-Type: application/json" \
  -d '{
    "cartId": "CART-12345",
    "items": [
      {"id": "p-001", "quantity": 2},
      {"id": "p-002", "quantity": 1}
    ],
    "shippingAddress": {
      "street": "Av. Siempre Viva 742",
      "city": "Springfield",
      "zoneId": "ZONE-A"
    },
    "paymentMethod": "CREDIT",
    "promoCode": "SUMMER2026"
  }'
```

### Ejemplo 2: Checkout sin código promocional

```bash
curl -X POST http://localhost:8000/discountCheckout/process \
  -H "Content-Type: application/json" \
  -d '{
    "cartId": "CART-67890",
    "items": [
      {"id": "p-003", "quantity": 5}
    ],
    "shippingAddress": {
      "street": "Calle Falsa 123",
      "city": "Buenos Aires",
      "zoneId": "ZONE-B"
    },
    "paymentMethod": "DEBIT"
  }'
```

### Ejemplo 3: Usando archivo JSON

Crear archivo `request.json`:

```json
{
  "cartId": "CART-99999",
  "items": [{ "id": "p-001", "quantity": 1 }],
  "shippingAddress": {
    "street": "Main Street 100",
    "city": "New York",
    "zoneId": "ZONE-C"
  },
  "paymentMethod": "CASH"
}
```

Ejecutar:

```bash
curl -X POST http://localhost:8000/discountCheckout/process \
  -H "Content-Type: application/json" \
  -d @request.json
```

## 🏗️ Arquitectura del Proyecto

El proyecto sigue **Arquitectura Hexagonal (Ports & Adapters)** con las siguientes capas:

```
src/main/java/quevedo/maximiliano/checkout/
│
├── 📦 domain/                    # Capa de Dominio (Lógica de negocio)
│   ├── entities/                 # Entidades del dominio
│   │   ├── Cart.java
│   │   ├── CartItem.java
│   │   ├── Product.java
│   │   ├── PaymentMethod.java
│   │   └── ShippingAddress.java
│   ├── exceptions/               # Excepciones del dominio
│   │   ├── CheckoutException.java
│   │   ├── InvalidCartException.java
│   │   ├── ProductNotFoundException.java
│   │   └── IllegalPaymentMethodException.java
│   ├── DiscountCheckout.java    # Agregado principal
│   ├── DiscountStrategy.java    # Estrategia de descuentos
│   ├── DiscountPromo.java        # Descuentos promocionales
│   └── DiscountPaymentMethod.java # Descuentos por método de pago
│
├── 📦 application/               # Capa de Aplicación (Casos de uso)
│   ├── dtos/                     # DTOs de entrada/salida
│   │   ├── DiscountCheckoutRequest.java
│   │   ├── DiscountCheckoutResponse.java
│   │   ├── CartItemRequest.java
│   │   ├── ShippingAddressRequest.java
│   │   └── DiscountDetail.java
│   ├── ports/
│   │   ├── inbound/              # Puertos de entrada
│   │   │   └── DiscountCheckoutController.java
│   │   └── outbound/             # Puertos de salida
│   │       ├── ProductRepository.java
│   │       └── DiscountRepository.java
│   └── services/                 # Servicios de aplicación
│       ├── DiscountCheckoutService.java
│       └── DiscountCheckoutServiceImpl.java
│
└── 📦 infrastructure/            # Capa de Infraestructura (Adaptadores)
    ├── adapters/                 # Implementaciones de repositorios
    │   ├── InMemoryProductRepository.java
    │   └── InMemoryDiscountRepository.java
    └── config/                   # Configuraciones
        └── OpenApiConfig.java
```

### Principios Aplicados

- ✅ **Domain-Driven Design (DDD)**: Modelo de dominio rico y expresivo
- ✅ **Arquitectura Hexagonal**: Separación de capas y dependencias
- ✅ **SOLID**: Principios de diseño orientado a objetos
- ✅ **Strategy Pattern**: Para diferentes tipos de descuentos
- ✅ **Repository Pattern**: Para abstracción de persistencia

## 🛠️ Tecnologías Utilizadas

| Tecnología        | Versión | Propósito                       |
| ----------------- | ------- | ------------------------------- |
| Java              | 21      | Lenguaje de programación        |
| Spring Boot       | 4.0.2   | Framework web                   |
| Spring Web MVC    | 4.0.2   | REST API                        |
| SpringDoc OpenAPI | 2.3.0   | Documentación Swagger           |
| Maven             | 3.x     | Gestión de dependencias         |
| Lombok            | Latest  | Reducción de código boilerplate |

## 🧪 Ejecutar Tests

```bash
./mvnw test
```

En Windows:

```cmd
mvnw.cmd test
```

## 📦 Generar JAR Ejecutable

```bash
./mvnw clean package
```

El archivo JAR se generará en: `target/checkout-0.0.1-SNAPSHOT.jar`

Para ejecutarlo:

```bash
java -jar target/checkout-0.0.1-SNAPSHOT.jar
```

## ⚙️ Configuración

El archivo de configuración se encuentra en: `src/main/resources/application.properties`

```properties
# Nombre de la aplicación
spring.application.name=checkout

# Puerto del servidor
server.port=8000

# Configuración de Swagger/OpenAPI
springdoc.api-docs.path=/v1/api-docs
springdoc.swagger-ui.path=/swagger-ui.html
springdoc.swagger-ui.enabled=true
```

Para cambiar el puerto, modifica `server.port=8000` por el puerto deseado.

## 🐛 Solución de Problemas

### Error: "Java version not found"

- Verifica que tienes Java 21: `java -version`
- Configura JAVA_HOME correctamente

### Error: "Permission denied" en mvnw

```bash
chmod +x mvnw
```

### La aplicación no arranca

- Verifica que el puerto 8000 no esté en uso: `lsof -i :8000` (macOS/Linux)
- Cambia el puerto en `application.properties`

### Error 404 al acceder a Swagger

- Verifica que la aplicación esté corriendo: `curl http://localhost:8000/v1/api-docs`
- URL correcta: http://localhost:8000/swagger-ui.html (con `/swagger-ui.html`)

## 👨‍💻 Autor

**Maximiliano Quevedo**

- Email: maxquevedo@gmail.com
- GitHub: [@maxquevedo](https://github.com/maxquevedo)

## 📄 Licencia

Este proyecto está bajo la licencia CC BY-NC 4.0 - ver [LICENSE](LICENSE.md) para más detalles.

---

**¿Necesitas ayuda?** Abre un issue en el repositorio o contacta al autor.
